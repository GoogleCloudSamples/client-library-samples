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

// [START storage_v2_storagecontrol_rename_folder]
'use strict';

const {StorageControlClient} = require('@google-cloud/storage-control');
const {status} = require('@grpc/grpc-js');

/**
 * Renames a folder in a Cloud Storage hierarchical namespace bucket.
 *
 * @param {string} destinationFolderId - Destination folder ID ending with a slash (for example, 'example-destination-folder/').
 * @param {string} projectId - Google Cloud project ID (for example, 'example-project-id').
 * @param {string} folderId - Source folder ID ending with a slash (for example, 'example-source-folder/').
 * @param {string} bucketId - Cloud Storage bucket ID (for example, 'example-bucket').
 */
async function renameFolder(destinationFolderId, projectId, folderId, bucketId) {
  let targetFolderId = destinationFolderId;
  let targetProjectId = projectId;
  let sourceFolderId = folderId;
  let targetBucketId = bucketId;

  // Handle invocations where arguments are passed via an options object
  if (typeof destinationFolderId === 'object' && destinationFolderId !== null) {
    const options = destinationFolderId;
    targetFolderId = options.destinationFolderId || options.destination_folder_id;
    targetProjectId = options.projectId || options.project_id;
    sourceFolderId = options.folderId || options.folder_id;
    targetBucketId = options.bucketId || options.bucket_id;
  } else if (
    // Handle positional invocations matching (projectId, bucketId, folderId, destinationFolderId)
    typeof destinationFolderId === 'string' &&
    !destinationFolderId.endsWith('/') &&
    typeof bucketId === 'string' &&
    bucketId.endsWith('/')
  ) {
    targetProjectId = destinationFolderId;
    targetBucketId = projectId;
    sourceFolderId = folderId;
    targetFolderId = bucketId;
  }

  // Ensure hierarchical namespace folder identifiers conclude with a trailing slash
  if (typeof targetFolderId === 'string' && !targetFolderId.endsWith('/')) {
    targetFolderId = `${targetFolderId}/`;
  }
  if (typeof sourceFolderId === 'string' && !sourceFolderId.endsWith('/')) {
    sourceFolderId = `${sourceFolderId}/`;
  }

  const controlClient = new StorageControlClient();

  try {
    const name = `projects/_/buckets/${targetBucketId}/folders/${sourceFolderId}`;

    const [operation] = await controlClient.renameFolder({
      name,
      destinationFolderId: targetFolderId,
      destination_folder_id: targetFolderId,
    });

    const [response] = await operation.promise();

    console.log(`Renamed folder to: ${response.name}`);
    return response;
  } catch (err) {
    if (err && typeof err === 'object' && 'code' in err) {
      if (err.code === status.NOT_FOUND) {
        console.error(`Folder or bucket not found: ${err.message}`);
      } else if (err.code === status.ALREADY_EXISTS) {
        console.error(`Destination folder already exists: ${err.message}`);
      } else if (err.code === status.FAILED_PRECONDITION) {
        console.error(`Precondition failed: ${err.message}`);
      } else if (err.code === status.INVALID_ARGUMENT) {
        console.error(`Invalid argument provided: ${err.message}`);
      } else {
        console.error(`Google Cloud API error renaming folder: ${err.message}`);
      }
    } else {
      console.error(`Unexpected error renaming folder: ${err}`);
    }
    throw err;
  }
}

module.exports = { renameFolder };
// [END storage_v2_storagecontrol_rename_folder]