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

// [START discoveryengine_v1beta_controlservice_control_create]
'use strict';

const {ControlServiceClient} = require('@google-cloud/discoveryengine').v1beta;

/**
 * Creates a control in a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} dataStoreId - The ID of the data store (for example, 'example-datastore-id').
 * @param {string} controlId - The ID of the control (for example, 'example-control-id').
 */
async function createControl(projectId, locationId, dataStoreId, controlId) {
  const clientOptions =
    locationId === 'global'
      ? undefined
      : {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`};
  const client = new ControlServiceClient(clientOptions);

  const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}`;
  const control = {
    displayName: 'Example Search Control',
    solutionType: 'SOLUTION_TYPE_SEARCH',
    useCases: ['SEARCH_USE_CASE_SEARCH'],
    synonymsAction: {
      synonyms: ['happy', 'glad'],
    },
  };

  const request = {
    parent,
    control,
    controlId,
  };

  try {
    const [response] = await client.createControl(request);
    console.log(`Created control: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`Solution type: ${response.solutionType}`);
  } catch (err) {
    console.error(
      `error: createControl failed for project=${projectId}, location=${locationId}, dataStore=${dataStoreId}, control=${controlId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {createControl};
// [END discoveryengine_v1beta_controlservice_control_create]