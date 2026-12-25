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

// [START storage_v2_storagecontrol_storagelayout_get]

const {StorageControlClient} = require('@google-cloud/storage-control');
const {status} = require('@grpc/grpc-js');

const client = new StorageControlClient();

/**
 * Retrieves the storage layout configuration for a Cloud Storage bucket.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} bucketId - The Cloud Storage bucket name.
 */
async function getStorageLayout(projectId, bucketId) {
  try {
    // Storage Control uses '_' for the project ID because Cloud Storage bucket names are globally unique.
    const name = `projects/_/buckets/${bucketId}/storageLayout`;

    const request = {
      name,
    };

    const [response] = await client.getStorageLayout(request);

    console.log(`Storage layout name: ${response.name}`);
    console.log(`Location: ${response.location}`);
    console.log(`Location type: ${response.locationType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetStorageLayout request failed for bucket ${bucketId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END storage_v2_storagecontrol_storagelayout_get]

module.exports = { getStorageLayout };