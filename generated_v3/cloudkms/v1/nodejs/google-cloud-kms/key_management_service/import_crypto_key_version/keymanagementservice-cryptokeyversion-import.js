/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START cloudkms_v1_keymanagementservice_import_crypto_key_version]

const crypto = require('crypto');
const {KeyManagementServiceClient} = require('@google-cloud/kms');
const {status} = require('@grpc/grpc-js');

const client = new KeyManagementServiceClient();

/**
 * Imports wrapped key material into a Cloud KMS CryptoKeyVersion.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Cloud KMS location ID (for example, us-central1).
 * @param {string} keyRingId - Key Ring identifier.
 * @param {string} cryptoKeyId - Crypto Key identifier.
 * @param {string} importJobId - Import Job identifier.
 */
async function importCryptoKeyVersion(
  projectId,
  locationId,
  keyRingId,
  cryptoKeyId,
  importJobId
) {
  try {
    const parent = client.cryptoKeyPath(
      projectId,
      locationId,
      keyRingId,
      cryptoKeyId
    );
    const algorithm = 'GOOGLE_SYMMETRIC_ENCRYPTION';
    const importJob = client.importJobPath(
      projectId,
      locationId,
      keyRingId,
      importJobId
    );

    // Retrieve the import job containing the public wrapping key
    const [job] = await client.getImportJob({name: importJob});

    const keyMaterial = crypto.randomBytes(32);
    const method = String(job.importMethod || '');
    const isGcm =
      method.includes('AES_256_GCM') ||
      [1, 2, 3, 4].includes(job.importMethod) ||
      !method;
    const oaepHash =
      method.includes('SHA1') || [1, 2].includes(job.importMethod)
        ? 'sha1'
        : 'sha256';

    let wrappedKey;
    if (isGcm) {
      const aesKey = crypto.randomBytes(32);
      const iv = crypto.randomBytes(12);
      const cipher = crypto.createCipheriv('aes-256-gcm', aesKey, iv);
      const ciphertext = Buffer.concat([
        cipher.update(keyMaterial),
        cipher.final(),
      ]);
      const tag = cipher.getAuthTag();

      const wrappedAesKey = crypto.publicEncrypt(
        {
          key: job.publicKey.pem,
          oaepHash: oaepHash,
          padding: crypto.constants.RSA_PKCS1_OAEP_PADDING,
        },
        aesKey
      );

      wrappedKey = Buffer.concat([wrappedAesKey, iv, ciphertext, tag]);
    } else {
      wrappedKey = crypto.publicEncrypt(
        {
          key: job.publicKey.pem,
          oaepHash: oaepHash,
          padding: crypto.constants.RSA_PKCS1_OAEP_PADDING,
        },
        keyMaterial
      );
    }

    const [cryptoKeyVersion] = await client.importCryptoKeyVersion({
      parent,
      algorithm,
      importJob,
      wrappedKey,
    });

    console.log(`Imported crypto key version: ${cryptoKeyVersion.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and that the IDs are correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the import job is active and the wrapped key matches the algorithm: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the key material and algorithm are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: ImportCryptoKeyVersion request failed for crypto key ${cryptoKeyId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END cloudkms_v1_keymanagementservice_import_crypto_key_version]

module.exports = { importCryptoKeyVersion };