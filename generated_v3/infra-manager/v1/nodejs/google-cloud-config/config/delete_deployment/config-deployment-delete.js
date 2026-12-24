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

// [START infra-manager_v1_config_deployment_delete]
'use strict';

const {ConfigClient} = require('@google-cloud/config');

const client = new ConfigClient();

/**
 * Deletes an Infrastructure Manager deployment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} deploymentId - The caller-specified identifier of the deployment to delete.
 */
async function deleteDeployment(projectId, locationId, deploymentId) {
  try {
    const name = client.deploymentPath(projectId, locationId, deploymentId);

    // DeleteDeployment initiates a long-running operation
    const [operation] = await client.deleteDeployment({
      name,
      force: true,
    });

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();
    console.log(`Deleted deployment: ${response.name || name}`);
  } catch (err) {
    console.error(
      `error: failed to delete deployment ${deploymentId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteDeployment };
// [END infra-manager_v1_config_deployment_delete]