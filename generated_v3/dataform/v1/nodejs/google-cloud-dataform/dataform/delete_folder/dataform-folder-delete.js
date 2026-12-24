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

// [START dataform_v1_dataform_folder_delete]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Deletes an existing Dataform folder.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dataform folder resides.
 * @param {string} folderId - The server-generated ID of the Dataform folder to delete.
 */
async function deleteFolder(projectId, locationId, folderId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/folders/${folderId}`;
    await client.deleteFolder({name});
    console.log(`Deleted folder: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the folder exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteFolder request failed for folder ${folderId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataform_v1_dataform_folder_delete]

module.exports = { deleteFolder };