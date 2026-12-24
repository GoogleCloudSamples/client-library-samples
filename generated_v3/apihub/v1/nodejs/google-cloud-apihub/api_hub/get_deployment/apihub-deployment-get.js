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

// [START apihub_v1_apihub_deployment_get]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Retrieves a deployment from API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us-central1').
 * @param {string} deploymentId - The ID of the deployment to retrieve.
 */
async function getDeployment(projectId, locationId, deploymentId) {
  const name = `projects/${projectId}/locations/${locationId}/deployments/${deploymentId}`;

  try {
    const request = {
      name,
    };

    const [deployment] = await client.getDeployment(request);

    console.log(`Deployment retrieved: ${deployment.name}`);
    console.log(`Display name: ${deployment.displayName}`);
    console.log(`Target resource URI: ${deployment.resourceUri}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Deployment not found (projectId=${projectId}, locationId=${locationId}, deploymentId=${deploymentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing deployment (projectId=${projectId}, locationId=${locationId}, deploymentId=${deploymentId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve deployment (projectId=${projectId}, locationId=${locationId}, deploymentId=${deploymentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getDeployment };
// [END apihub_v1_apihub_deployment_get]