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

// [START discoveryengine_v1_controlservice_control_get]
'use strict';

const {ControlServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new ControlServiceClient();

/**
 * Retrieves a control from a DataStore.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} dataStoreId - The ID of the DataStore containing the Control.
 * @param {string} controlId - The ID of the Control to retrieve.
 */
async function getControl(projectId, locationId, dataStoreId, controlId) {
  try {
    // Construct the resource name for the target control.
    const name = `projects/${projectId}/locations/${locationId}/collections/default_collection/dataStores/${dataStoreId}/controls/${controlId}`;

    const request = {
      name,
    };

    const [response] = await client.getControl(request);

    console.log(`Retrieved control: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Solution type: ${response.solutionType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: control not found (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, control=${controlId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, control=${controlId}): ${err.message}`);
    } else {
      console.error(`error: failed to get control (project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, control=${controlId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getControl };
// [END discoveryengine_v1_controlservice_control_get]