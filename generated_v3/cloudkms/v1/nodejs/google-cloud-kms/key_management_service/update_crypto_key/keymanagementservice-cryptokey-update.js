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

// [START cloudkms_v1_keymanagementservice_cryptokey_update]

const {KeyManagementServiceClient} = require('@google-cloud/kms');
const {status} = require('@grpc/grpc-js');

const client = new KeyManagementServiceClient();

/**
 * Use the updateCryptoKey method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the KMS KeyRing, such as 'global' or a regional location.
 * @param {string} keyRingId - The caller-chosen identifier of the KMS KeyRing, matching '[a-zA-Z0-9_-]{1,63}'.
 * @param {string} cryptoKeyId - The caller-chosen identifier of the KMS CryptoKey, matching '[a-zA-Z0-9_-]{1,63}'.
 */
async function updateCryptoKey(projectId, locationId, keyRingId, cryptoKeyId) {
  try {
    const keyName = client.cryptoKeyPath(
      projectId,
      locationId,
      keyRingId,
      cryptoKeyId
    );

    const updateMask = {
      paths: ['labels'],
    };

    const cryptoKey = {
      name: keyName,
      labels: {
        environment: 'test',
      },
    };

    const [updatedKey] = await client.updateCryptoKey({
      cryptoKey,
      updateMask,
    });

    console.log(`Updated CryptoKey: ${updatedKey.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the resource exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateCryptoKey request failed for key ${cryptoKeyId} in key ring ${keyRingId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudkms_v1_keymanagementservice_cryptokey_update]

module.exports = { updateCryptoKey };