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

// [START cloudkms_v1_keymanagementservice_cryptokey_create]

const {KeyManagementServiceClient} = require('@google-cloud/kms');
const {status} = require('@grpc/grpc-js');

const client = new KeyManagementServiceClient();

/**
 * Use the createCryptoKey method
 *
 * @param {string} cryptoKeyId - Caller-specified ID for the CryptoKey to create. Must be unique within the KeyRing and match '[a-zA-Z0-9_-]{1,63}'.
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - The location of the KeyRing (for example, 'global' or 'us-central1').
 * @param {string} keyRingId - The ID of the parent KeyRing.
 */
async function createCryptoKey(cryptoKeyId, projectId, locationId, keyRingId) {
  try {
    const parent = client.keyRingPath(projectId, locationId, keyRingId);
    const cryptoKey = {
      purpose: 'ENCRYPT_DECRYPT',
      versionTemplate: {
        algorithm: 'GOOGLE_SYMMETRIC_ENCRYPTION',
      },
    };

    const [createdCryptoKey] = await client.createCryptoKey({
      parent,
      cryptoKeyId,
      cryptoKey,
    });

    console.log(`Created crypto key: ${createdCryptoKey.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Error: Verify that the key ID is unique within the key ring: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`Error: Verify that the parent project, location, and key ring exist: ${err.message}`);
    } else {
      console.error(
        `Error: CreateCryptoKey request failed for key ${cryptoKeyId} in key ring ${keyRingId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudkms_v1_keymanagementservice_cryptokey_create]

module.exports = { createCryptoKey };