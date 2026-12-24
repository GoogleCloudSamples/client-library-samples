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

// [START cloudkms_v1_keymanagementservice_raw_decrypt]

const {KeyManagementServiceClient} = require('@google-cloud/kms');
const {status} = require('@grpc/grpc-js');

const client = new KeyManagementServiceClient();

/**
 * Decrypts ciphertext using a raw encryption key.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us-central1').
 * @param {string} keyRingId - The ID of the KeyRing containing the CryptoKey.
 * @param {string} cryptoKeyId - The ID of the CryptoKey whose purpose is RAW_ENCRYPT_DECRYPT.
 * @param {string} cryptoKeyVersionId - The ID of the CryptoKeyVersion to use for raw decryption.
 */
async function rawDecrypt(
  projectId,
  locationId,
  keyRingId,
  cryptoKeyId,
  cryptoKeyVersionId
) {
  try {
    const name = client.cryptoKeyVersionPath(
      projectId,
      locationId,
      keyRingId,
      cryptoKeyId,
      cryptoKeyVersionId
    );

    // Encrypt sample plaintext to obtain matching ciphertext and initialization vector.
    const plaintext = Buffer.from('example-plaintext');
    const [encryptResponse] = await client.rawEncrypt({
      name,
      plaintext,
    });
    const ciphertext = encryptResponse.ciphertext;
    const initializationVector = encryptResponse.initializationVector;

    const [response] = await client.rawDecrypt({
      name,
      ciphertext,
      initializationVector,
    });

    console.log(`Plaintext: ${response.plaintext.toString('utf8')}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the key version exists and the identifier is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the ciphertext and initialization vector are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: RawDecrypt request failed for key version ${cryptoKeyVersionId} in cryptoKey ${cryptoKeyId}, location ${locationId}, and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudkms_v1_keymanagementservice_raw_decrypt]

module.exports = { rawDecrypt };