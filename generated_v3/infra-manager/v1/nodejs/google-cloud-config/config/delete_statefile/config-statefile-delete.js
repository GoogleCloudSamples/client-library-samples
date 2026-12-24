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

// [START infra-manager_v1_config_statefile_delete]
'use strict';

const {ConfigClient} = require('@google-cloud/config');

const client = new ConfigClient();

/**
 * Deletes the Terraform state file for a locked Infrastructure Manager deployment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} deploymentId - ID of the Deployment (for example, 'example-deployment-id')
 * @param {string} lockId - The lock ID verifying that the caller previously locked the deployment.
 */
async function deleteStatefile(projectId, locationId, deploymentId, lockId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/deployments/${deploymentId}`;
    const request = {
      name,
      lockId,
    };

    // Delete the statefile associated with the deployment.
    await client.deleteStatefile(request);
    console.log(`Deleted statefile for deployment: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete statefile for project=${projectId} location=${locationId} deployment=${deploymentId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteStatefile };
// [END infra-manager_v1_config_statefile_delete]