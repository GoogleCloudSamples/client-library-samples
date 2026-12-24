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

// [START dlp_v2_dlpservice_discoveryconfig_update]
'use strict';

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Updates an existing discovery configuration in Sensitive Data Protection.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Location or region for the discovery config, for example, 'global' or 'us-central1'.
 * @param {string} discoveryConfigId - Identifier of the discovery config to update.
 */
async function updateDiscoveryConfig(projectId, locationId, discoveryConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/discoveryConfigs/${discoveryConfigId}`;
    const discoveryConfig = {
      displayName: 'Updated Discovery Config',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      name,
      discoveryConfig,
      updateMask,
    };

    const [response] = await client.updateDiscoveryConfig(request);
    console.log(`Updated discovery config: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Status: ${response.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Discovery config not found (projectId=${projectId}, locationId=${locationId}, discoveryConfigId=${discoveryConfigId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, locationId=${locationId}, discoveryConfigId=${discoveryConfigId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, discoveryConfigId=${discoveryConfigId}): ${err.message}`);
    } else {
      console.error(`error: updateDiscoveryConfig failed (projectId=${projectId}, locationId=${locationId}, discoveryConfigId=${discoveryConfigId}, code=${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateDiscoveryConfig };
// [END dlp_v2_dlpservice_discoveryconfig_update]