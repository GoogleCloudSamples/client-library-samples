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

// [START infra-manager_v1_config_deployment_get]
'use strict';

const {ConfigClient} = require('@google-cloud/config');

const client = new ConfigClient();

/**
 * Retrieves details of an existing Infrastructure Manager deployment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the deployment resides (for example, 'us-central1').
 * @param {string} deploymentId - Caller-specified ID of an existing deployment to retrieve (for example, 'example-deployment').
 */
async function getDeployment(projectId, locationId, deploymentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/deployments/${deploymentId}`;

    const [deployment] = await client.getDeployment({name});

    console.log(`Deployment Name: ${deployment.name}`);
    if (deployment.createTime && deployment.createTime.seconds) {
      const createdAt = new Date(Number(deployment.createTime.seconds) * 1000).toISOString();
      console.log(`Create Time: ${createdAt}`);
    }
    console.log(`State: ${deployment.state}`);
  } catch (err) {
    console.error(
      `error: getDeployment failed for project=${projectId}, location=${locationId}, deployment=${deploymentId}: ${err.message}`,
    );
    throw err;
  }
}

module.exports = { getDeployment };
// [END infra-manager_v1_config_deployment_get]