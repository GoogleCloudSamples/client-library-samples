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

// [START ces_v1_agentservice_deployment_delete]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a CES deployment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or location where the app and deployment reside (for example, 'us').
 * @param {string} appId - The ID of the parent App (for example, 'example-app-id').
 * @param {string} deploymentId - The ID of the Deployment to delete (for example, 'example-deployment-id').
 */
async function deleteDeployment(projectId, locationId, appId, deploymentId) {
  const client = new AgentServiceClient();

  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/deployments/${deploymentId}`;

    const request = {
      name,
    };

    await client.deleteDeployment(request);
    console.log(`Deleted deployment: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Deployment not found (projectId=${projectId}, locationId=${locationId}, appId=${appId}, deploymentId=${deploymentId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied when deleting deployment (projectId=${projectId}, locationId=${locationId}, appId=${appId}, deploymentId=${deploymentId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to delete deployment (projectId=${projectId}, locationId=${locationId}, appId=${appId}, deploymentId=${deploymentId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteDeployment };
// [END ces_v1_agentservice_deployment_delete]