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

// [START ces_v1_agentservice_deployment_create]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');

const client = new AgentServiceClient({fallback: true});

/**
 * Creates a deployment for an agent application.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us')
 * @param {string} appId - ID of the App (for example, 'example-app-id')
 * @param {string} deploymentId - Caller-specified ID for the deployment (for example, 'example-deployment-id')
 */
async function createDeployment(projectId, locationId, appId, deploymentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const deployment = {
      displayName: 'Sample Deployment',
      channelProfile: {
        channelType: 'WEB_UI',
      },
    };

    const [response] = await client.createDeployment({
      parent,
      deployment,
      deploymentId,
    });

    console.log(`Created deployment: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(
        `Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
    if (response.channelProfile && response.channelProfile.channelType) {
      console.log(`Channel Type: ${response.channelProfile.channelType}`);
    }
  } catch (err) {
    console.error(
      `error: failed to create deployment (project=${projectId}, location=${locationId}, app=${appId}, deployment=${deploymentId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { createDeployment };
// [END ces_v1_agentservice_deployment_create]