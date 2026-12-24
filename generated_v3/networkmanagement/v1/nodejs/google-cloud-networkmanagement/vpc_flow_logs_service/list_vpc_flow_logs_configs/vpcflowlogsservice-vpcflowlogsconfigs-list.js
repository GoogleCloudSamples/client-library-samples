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

// [START networkmanagement_v1_vpcflowlogsservice_vpcflowlogsconfigs_list]
'use strict';

const {VpcFlowLogsServiceClient} = require('@google-cloud/network-management');
const {status} = require('@grpc/grpc-js');

const client = new VpcFlowLogsServiceClient();

/**
 * List VPC Flow Logs configurations in a specified location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 */
async function listVpcFlowLogsConfigs(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [configs] = await client.listVpcFlowLogsConfigs(request);

    for (const config of configs) {
      console.log(`Configuration name: ${config.name}`);
      console.log(`State: ${config.state}`);
    }
    console.log(`Retrieved ${configs.length} VPC Flow Logs configuration(s).`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found in project=${projectId} location=${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied in project=${projectId} location=${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId} location=${locationId}: ${err.message}`);
    } else {
      console.error(`error: listVpcFlowLogsConfigs failed for project=${projectId} location=${locationId} code=${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listVpcFlowLogsConfigs };
// [END networkmanagement_v1_vpcflowlogsservice_vpcflowlogsconfigs_list]