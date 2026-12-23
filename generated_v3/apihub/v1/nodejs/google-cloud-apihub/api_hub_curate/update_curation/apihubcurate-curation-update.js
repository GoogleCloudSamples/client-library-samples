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

// [START apihub_v1_apihubcurate_curation_update]
'use strict';

const {ApiHubCurateClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubCurateClient();

/**
 * Updates the description of an existing curation resource in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} curationId - ID of the Curation (for example, 'example-curation-id')
 */
async function updateCuration(projectId, locationId, curationId) {
  try {
    const curation = {
      name: `projects/${projectId}/locations/${locationId}/curations/${curationId}`,
      description: 'Updated curation description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      curation,
      updateMask,
    };

    const [response] = await client.updateCuration(request);
    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: curation resource ${curationId} not found in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument updating curation ${curationId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied updating curation ${curationId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to update curation ${curationId} in project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateCuration };
// [END apihub_v1_apihubcurate_curation_update]