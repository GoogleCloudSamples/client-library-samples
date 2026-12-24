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

// [START networkmanagement_v1beta1_vpcflowlogsservice_show_effective_flow_logs_configs]

const {VpcFlowLogsServiceClient} = require('@google-cloud/network-management');
const {status} = require('@grpc/grpc-js');

const client = new VpcFlowLogsServiceClient();

/**
 * Use the showEffectiveFlowLogsConfigs method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or global). For VpcFlowLogsService, this must be 'global'.
 * @param {string} networkId - The ID of the VPC network to inspect for effective flow logs configs.
 */
async function showEffectiveFlowLogsConfigs(projectId, locationId, networkId) {
  try {
    const resource = `projects/${projectId}/global/networks/${networkId}`;
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
      resource,
    };

    const [response] = await client.showEffectiveFlowLogsConfigs(request);

    const configs = Array.isArray(response)
      ? response
      : response?.effectiveFlowLogsConfigs || [];

    console.log(
      `Retrieved ${configs.length} effective VPC Flow Logs configuration(s).`
    );
    for (const config of configs) {
      console.log(`- Configuration: ${config.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ShowEffectiveFlowLogsConfigs request failed for network ${networkId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkmanagement_v1beta1_vpcflowlogsservice_show_effective_flow_logs_configs]

module.exports = { showEffectiveFlowLogsConfigs };