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

// [START apihub_v1_apihubcurate_curation_create]
'use strict';

const {ApiHubCurateClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubCurateClient();

/**
 * Creates a curation resource in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} curationId - The ID for the curation resource (for example, 'example-curation').
 */
async function createCuration(projectId, locationId, curationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const curation = {
      displayName: 'Example Curation',
      description: 'Curation instance created for API Hub',
      endpoint: {
        applicationIntegrationEndpointDetails: {
          uri: `https://integrations.googleapis.com/v1/projects/${projectId}/locations/${locationId}/integrations/example-integration:execute`,
          triggerId: 'api_trigger/example_trigger',
        },
      },
    };

    const request = {
      parent,
      curationId,
      curation,
    };

    const [response] = await client.createCuration(request);
    console.log(`Curation created: ${response.name} (displayName=${response.displayName})`);
  } catch (err) {
    if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed creating curation ${curationId} in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Curation already exists: ${curationId} in ${projectId}/${locationId}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument creating curation ${curationId} in ${projectId}/${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to create curation ${curationId} in ${projectId}/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {createCuration};
// [END apihub_v1_apihubcurate_curation_create]