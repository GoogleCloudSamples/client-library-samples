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

// [START file_v1beta1_cloudfilestoremanager_instance_delete]

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore');
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Use the deleteInstance method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or zone) of the Filestore instance.
 * @param {string} instanceId - The ID of the Filestore instance to delete.
 */
async function deleteInstance(projectId, locationId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

    const [operation] = await client.deleteInstance({name});
    await operation.promise();

    console.log(`Deleted Filestore instance: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteInstance request failed for instance ${instanceId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END file_v1beta1_cloudfilestoremanager_instance_delete]

module.exports = { deleteInstance };