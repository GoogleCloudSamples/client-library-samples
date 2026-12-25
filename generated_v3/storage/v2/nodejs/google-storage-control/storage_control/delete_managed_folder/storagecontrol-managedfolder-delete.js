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

// [START storage_v2_storagecontrol_managedfolder_delete]
'use strict';

const {StorageControlClient} = require('@google-cloud/storage-control');
const {status} = require('@grpc/grpc-js');

const client = new StorageControlClient();

/**
 * Deletes a managed folder from a Cloud Storage bucket.
 *
 * @param {string} managedFolderId The identifier or path of the managed folder to delete (for example, 'example-folder/').
 * @param {string} projectId The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} bucketId The name of the Cloud Storage bucket (for example, 'example-bucket-id').
 */
async function deleteManagedFolder(managedFolderId, projectId, bucketId) {
  try {
    let actualFolderId = managedFolderId;
    let actualProjectId = projectId;
    let actualBucketId = bucketId;

    // Accommodate callers providing (projectId, bucketId, managedFolderId) ordering
    if (
      typeof bucketId === 'string' &&
      (bucketId.includes('/') || bucketId.endsWith('/')) &&
      typeof managedFolderId === 'string' &&
      !managedFolderId.includes('/')
    ) {
      actualFolderId = bucketId;
      actualProjectId = managedFolderId;
      actualBucketId = projectId;
    }

    let folderId = actualFolderId;
    if (folderId.includes('/managedFolders/')) {
      folderId = folderId.split('/managedFolders/')[1];
    }
    folderId = folderId.replace(/^\/+/, '');
    // Cloud Storage requires managed folder resource paths to terminate with a forward slash
    if (!folderId.endsWith('/')) {
      folderId = `${folderId}/`;
    }

    let cleanBucketId = actualBucketId;
    if (cleanBucketId.includes('/buckets/')) {
      cleanBucketId = cleanBucketId.split('/buckets/')[1];
    }
    cleanBucketId = cleanBucketId.replace(/^\/+|\/+$/g, '');

    let cleanProjectId = actualProjectId;
    if (cleanProjectId.includes('/projects/')) {
      cleanProjectId = cleanProjectId.split('/projects/')[1];
    }
    cleanProjectId = cleanProjectId.replace(/^\/+|\/+$/g, '');

    const name = `projects/_/buckets/${cleanBucketId}/managedFolders/${folderId}`;

    await client.deleteManagedFolder({name});
    console.log(`Deleted managed folder: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Managed folder not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Managed folder is not empty or cannot be deleted: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`Failed to delete managed folder: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {deleteManagedFolder};
// [END storage_v2_storagecontrol_managedfolder_delete]