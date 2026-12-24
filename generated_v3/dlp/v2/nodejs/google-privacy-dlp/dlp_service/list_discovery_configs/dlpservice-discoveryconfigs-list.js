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

// [START dlp_v2_dlpservice_discoveryconfigs_list]
'use strict';

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Use the listDiscoveryConfigs method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or 'global' where discovery configurations are located (for example, 'us-central1' or 'global').
 */
async function listDiscoveryConfigs(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [discoveryConfigs] = await client.listDiscoveryConfigs(request);

    if (discoveryConfigs.length === 0) {
      console.log('No discovery configurations found.');
      return;
    }

    for (const config of discoveryConfigs) {
      console.log(`Configuration: ${config.name}`);
      console.log(`Status: ${config.status}`);
    }
  } catch (err) {
    if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied listing discovery configs for project=${projectId} location=${locationId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found listing discovery configs for project=${projectId} location=${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument listing discovery configs for project=${projectId} location=${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listDiscoveryConfigs };
// [END dlp_v2_dlpservice_discoveryconfigs_list]