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

// [START networkmanagement_v1beta1_vpcflowlogsservice_vpcflowlogsconfig_get]
'use strict';

const {VpcFlowLogsServiceClient} = require('@google-cloud/network-management');
const {status} = require('@grpc/grpc-js');

const client = new VpcFlowLogsServiceClient();

/**
 * Use the getVpcFlowLogsConfig method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} vpcFlowLogsConfigId - ID of the VpcFlowLogsConfig (for example, 'example-vpcflowlogsconfig-id')
 * @param {string} locationId - The Google Cloud location ID. For VPC Flow Logs configs, this service requires 'global'.
 */
async function getVpcFlowLogsConfig(projectId, vpcFlowLogsConfigId, locationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/vpcFlowLogsConfigs/${vpcFlowLogsConfigId}`;

    const request = {
      name,
    };

    const [response] = await client.getVpcFlowLogsConfig(request);

    console.log(`Configuration name: ${response.name}`);
    console.log(`State: ${response.state}`);
    console.log(`Aggregation interval: ${response.aggregationInterval}`);
    console.log(`Flow sampling: ${response.flowSampling}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`VPC Flow Logs configuration not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing configuration: ${err.message}`);
    } else {
      console.error(`API error retrieving VPC Flow Logs configuration: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getVpcFlowLogsConfig };
// [END networkmanagement_v1beta1_vpcflowlogsservice_vpcflowlogsconfig_get]