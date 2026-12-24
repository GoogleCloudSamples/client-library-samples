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

// [START storage_v2_storagecontrol_folders_list]

const {StorageControlClient} = require('@google-cloud/storage-control');
const {status} = require('@grpc/grpc-js');

const client = new StorageControlClient();

/**
 * Lists folders in a Google Cloud Storage bucket.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} bucketId - The Cloud Storage bucket ID.
 */
async function listFolders(projectId, bucketId) {
  try {
    // Cloud Storage Control requires '_' as the project identifier for global-namespaced buckets.
    const parent = `projects/_/buckets/${bucketId}`;

    const [folders] = await client.listFolders({
      parent,
    });

    for (const folder of folders) {
      console.log(`Folder: ${folder.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListFolders request failed for bucket ${bucketId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END storage_v2_storagecontrol_folders_list]

module.exports = { listFolders };