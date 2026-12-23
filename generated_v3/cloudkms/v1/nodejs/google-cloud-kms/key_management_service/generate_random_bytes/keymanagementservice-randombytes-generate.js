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

// [START cloudkms_v1_keymanagementservice_generate_random_bytes]

const {KeyManagementServiceClient} = require('@google-cloud/kms');
const {status} = require('@grpc/grpc-js');

const client = new KeyManagementServiceClient();

/**
 * Use the generateRandomBytes method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Cloud KMS location ID.
 */
async function generateRandomBytes(projectId, locationId) {
  try {
    const location = client.locationPath(projectId, locationId);
    const lengthBytes = 32;
    const protectionLevel = 'HSM';

    const [response] = await client.generateRandomBytes({
      location,
      lengthBytes,
      protectionLevel,
    });

    console.log(
      `Generated ${response.data.length} random bytes: ${Buffer.from(response.data).toString('hex')}`
    );
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the location exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the requested byte length and protection level are supported: ${err.message}`
      );
    } else {
      console.error(
        `Error: GenerateRandomBytes request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudkms_v1_keymanagementservice_generate_random_bytes]

module.exports = { generateRandomBytes };