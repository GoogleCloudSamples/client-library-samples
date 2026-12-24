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

// [START dlp_v2_dlpservice_discoveryconfig_get]

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Retrieves details for a specific discovery configuration.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location or 'global' where the discovery config is stored.
 * @param {string} discoveryConfigId - The identifier of the discovery configuration, either user-specified or server-generated upon creation.
 */
async function getDiscoveryConfig(projectId, locationId, discoveryConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/discoveryConfigs/${discoveryConfigId}`;
    const request = {name};

    const [response] = await client.getDiscoveryConfig(request);
    console.log(`Discovery config: ${response.name}`);
    console.log(`Status: ${response.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetDiscoveryConfig request failed for discovery config ${discoveryConfigId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dlp_v2_dlpservice_discoveryconfig_get]

module.exports = { getDiscoveryConfig };