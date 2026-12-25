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

// [START cloudkms_v1_keymanagementservice_decapsulate]
'use strict';

const {KeyManagementServiceClient} = require('@google-cloud/kms');
const {status} = require('@grpc/grpc-js');

const client = new KeyManagementServiceClient();

/**
 * Decapsulates a shared secret using a Cloud KMS key encapsulation key.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Cloud KMS location ID (for example, 'global' or 'us-central1').
 * @param {string} keyRingId - The caller-chosen identifier of the KeyRing (1-63 characters, matching [a-zA-Z0-9_-]+).
 * @param {string} cryptoKeyId - The caller-chosen identifier of the CryptoKey configured with purpose KEY_ENCAPSULATION.
 * @param {string} cryptoKeyVersionId - The server-generated sequential ID of the CryptoKeyVersion (for example, '1') in state ENABLED.
 * @param {Buffer|Uint8Array} ciphertext - The ciphertext bytes produced from encapsulation with the specified CryptoKeyVersion public key.
 */
async function decapsulate(projectId, locationId, keyRingId, cryptoKeyId, cryptoKeyVersionId, ciphertext) {
  try {
    const name = client.cryptoKeyVersionPath(
      projectId,
      locationId,
      keyRingId,
      cryptoKeyId,
      cryptoKeyVersionId
    );

    const [response] = await client.decapsulate({
      name,
      ciphertext,
    });

    console.log(`Decapsulation completed successfully.`);
    console.log(`Shared secret length: ${response.sharedSecret.length} bytes`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`CryptoKeyVersion resource not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Precondition failed: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`Decapsulation failed: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { decapsulate };
// [END cloudkms_v1_keymanagementservice_decapsulate]