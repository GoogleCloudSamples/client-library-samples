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

// [START dlp_v2_dlpservice_discoveryconfig_delete]

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Use the deleteDiscoveryConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the discovery config (for example, 'global' or 'us-central1').
 * @param {string} discoveryConfigId - The identifier of the discovery config to delete. Can be caller-specified or server-generated.
 */
async function deleteDiscoveryConfig(projectId, locationId, discoveryConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/discoveryConfigs/${discoveryConfigId}`;
    const request = {
      name,
    };

    await client.deleteDiscoveryConfig(request);
    console.log(`Deleted discovery config: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: DeleteDiscoveryConfig request failed for discovery config ${discoveryConfigId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END dlp_v2_dlpservice_discoveryconfig_delete]

module.exports = { deleteDiscoveryConfig };