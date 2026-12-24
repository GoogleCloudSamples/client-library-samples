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

// [START apihub_v1_apihub_deployment_update]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');

const client = new ApiHubClient();

/**
 * Updates an existing deployment resource in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the API Hub deployment exists (for example, 'us-central1').
 * @param {string} deploymentId - The ID of the deployment to update.
 */
async function updateDeployment(projectId, locationId, deploymentId) {
  try {
    const updateMask = {
      paths: ['display_name'],
    };

    const deployment = {
      name: `projects/${projectId}/locations/${locationId}/deployments/${deploymentId}`,
      displayName: 'Updated Deployment Name',
    };

    const request = {
      deployment,
      updateMask,
    };

    const [response] = await client.updateDeployment(request);

    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.endpoints && response.endpoints.length > 0) {
      console.log(`Endpoints: ${response.endpoints.join(', ')}`);
    }
    if (response.resourceUri) {
      console.log(`Resource URI: ${response.resourceUri}`);
    }
    if (response.updateTime && response.updateTime.seconds) {
      console.log(`Update Time: ${new Date(Number(response.updateTime.seconds) * 1000).toISOString()}`);
    }
  } catch (err) {
    console.error(
      `error: failed to update deployment '${deploymentId}' in project '${projectId}' location '${locationId}': ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateDeployment };
// [END apihub_v1_apihub_deployment_update]