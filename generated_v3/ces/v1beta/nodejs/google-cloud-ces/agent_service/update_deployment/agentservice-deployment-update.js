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

// [START ces_v1beta_agentservice_deployment_update]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient({fallback: true});

/**
 * Updates the display name of an existing CES deployment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the CES app is deployed (for example, 'us-central1').
 * @param {string} appId - The ID of the parent CES App. Can be caller-chosen or server-assigned; retrieve it from an existing App.
 * @param {string} deploymentId - The ID of the deployment to update. Can be caller-chosen or server-assigned; retrieve it from an existing Deployment.
 */
async function updateDeployment(projectId, locationId, appId, deploymentId) {
  try {
    const deployment = {
      name: `projects/${projectId}/locations/${locationId}/apps/${appId}/deployments/${deploymentId}`,
      displayName: 'Updated Deployment',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      deployment,
      updateMask,
    };

    const [response] = await client.updateDeployment(request);
    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime?.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.channelProfile?.channelType) {
      console.log(`Channel Type: ${response.channelProfile.channelType}`);
    }
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId}, location=${locationId}, app=${appId}, deployment=${deploymentId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId}, location=${locationId}, app=${appId}, deployment=${deploymentId}: ${err.message}`);
    } else {
      console.error(`error: updateDeployment failed (code=${err.code}) for project=${projectId}, location=${locationId}, app=${appId}, deployment=${deploymentId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateDeployment };
// [END ces_v1beta_agentservice_deployment_update]