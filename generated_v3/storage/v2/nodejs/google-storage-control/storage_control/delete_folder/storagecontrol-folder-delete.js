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

// [START storage_v2_storagecontrol_folder_delete]
'use strict';

const {StorageControlClient} = require('@google-cloud/storage-control');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes an empty folder in a hierarchical namespace bucket.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} bucketId - ID of the hierarchical namespace enabled Cloud Storage bucket (for example, 'example-bucket').
 * @param {string} folderId - Folder path to delete, ending with a forward slash (for example, 'example-folder/').
 */
async function deleteFolder(projectId, bucketId, folderId) {
  const client = new StorageControlClient();

  // Cloud Storage folder resource names must use '_' as the project segment and no trailing slash.
  const formattedFolderId = folderId.endsWith('/')
    ? folderId.slice(0, -1)
    : folderId;
  const name = `projects/_/buckets/${bucketId}/folders/${formattedFolderId}`;

  try {
    await client.deleteFolder({name});
    console.log(`Deleted folder: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: folder not found (project=${projectId}, bucket=${bucketId}, folder=${folderId}): ${err.message}`,
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: folder is not empty (project=${projectId}, bucket=${bucketId}, folder=${folderId}): ${err.message}`,
      );
    } else {
      console.error(
        `error: failed to delete folder (project=${projectId}, bucket=${bucketId}, folder=${folderId}): ${err.message}`,
      );
    }
    throw err;
  }
}

module.exports = {deleteFolder};
// [END storage_v2_storagecontrol_folder_delete]