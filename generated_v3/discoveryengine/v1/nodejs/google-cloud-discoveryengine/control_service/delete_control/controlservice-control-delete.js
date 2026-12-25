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

// [START discoveryengine_v1_controlservice_control_delete]
'use strict';

const {ControlServiceClient} = require('@google-cloud/discoveryengine');

const client = new ControlServiceClient();

/**
 * Deletes a Discovery Engine control.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or multi-region where the data store is located (for example, 'global', 'us', or 'eu').
 * @param {string} dataStoreId - The ID of the DataStore containing the Control (for example, 'example-datastore-id').
 * @param {string} controlId - The ID of the Control to delete (1-63 characters, matching regex [a-z0-9-_], for example, 'example-control-id').
 */
async function deleteControl(projectId, locationId, dataStoreId, controlId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/default_collection/dataStores/${dataStoreId}/controls/${controlId}`;

    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-discoveryengine.googleapis.com`;
    }
    const controlServiceClient = locationId && locationId !== 'global'
      ? new ControlServiceClient(clientOptions)
      : client;

    await controlServiceClient.deleteControl({name});
    console.log(`Deleted control: ${name}`);
  } catch (err) {
    console.error(
      `error: Failed to delete control ${controlId} in project ${projectId}, location ${locationId}, dataStore ${dataStoreId}: ${err.message}`,
    );
    throw err;
  }
}

module.exports = { deleteControl };
// [END discoveryengine_v1_controlservice_control_delete]