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

// [START discoveryengine_v1_controlservice_controls_list]
'use strict';

const {ControlServiceClient} = require('@google-cloud/discoveryengine');

const client = new ControlServiceClient();

/**
 * Lists all controls for a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or multi-region where the service is located (typically 'global').
 * @param {string} dataStoreId - The ID of the data store (for example, 'example-data-store').
 */
async function listControls(projectId, locationId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;

    const request = {
      parent,
    };

    const [controls] = await client.listControls(request);

    console.log(`Retrieved ${controls.length} control(s):`);
    for (const control of controls) {
      console.log(`- Control Name: ${control.name}`);
      console.log(`  Display Name: ${control.displayName}`);
      console.log(`  Solution Type: ${control.solutionType}`);
    }
  } catch (err) {
    console.error(`error: listControls failed for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}: ${err.message}`);
    throw err;
  }
}

module.exports = { listControls };
// [END discoveryengine_v1_controlservice_controls_list]