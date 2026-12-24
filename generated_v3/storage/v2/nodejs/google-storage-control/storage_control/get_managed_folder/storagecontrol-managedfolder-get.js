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

// [START storage_v2_storagecontrol_managedfolder_get]
'use strict';

const {StorageControlClient} = require('@google-cloud/storage-control');
const {status} = require('@grpc/grpc-js');

const client = new StorageControlClient();

/**
 * Retrieves metadata for a managed folder.
 *
 * @param {string} projectId - The Google Cloud project ID where the Cloud Storage bucket resides.
 * @param {string} bucketId - The name of an existing Cloud Storage bucket that contains the managed folder.
 * @param {string} managedFolderId - The identifier of an existing managed folder within the bucket (for example, 'documents/').
 */
async function getManagedFolder(projectId, bucketId, managedFolderId) {
  try {
    let folderId = managedFolderId.includes('/managedFolders/')
      ? managedFolderId.split('/managedFolders/')[1]
      : managedFolderId;
    folderId = folderId.replace(/^\/+/, '');
    if (!folderId.endsWith('/')) {
      folderId = `${folderId}/`;
    }

    const name = `projects/_/buckets/${bucketId}/managedFolders/${folderId}`;

    const [managedFolder] = await client.getManagedFolder({name});

    console.log(`Managed folder retrieved: ${managedFolder.name}`);
    console.log(`Metageneration: ${managedFolder.metageneration}`);
    return managedFolder;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Managed folder not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else {
      console.error(`Error retrieving managed folder: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getManagedFolder};
// [END storage_v2_storagecontrol_managedfolder_get]