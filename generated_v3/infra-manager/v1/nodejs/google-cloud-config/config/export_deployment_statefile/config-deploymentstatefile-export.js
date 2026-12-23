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

// [START infra-manager_v1_config_export_deployment_statefile]
'use strict';

const {ConfigClient} = require('@google-cloud/config');

const client = new ConfigClient();

/**
 * Exports the Terraform state file for an existing deployment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} deploymentId - The caller-chosen ID of the existing Deployment from which to export the state file.
 */
async function exportDeploymentStatefile(projectId, locationId, deploymentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/deployments/${deploymentId}`;

    const [response] = await client.exportDeploymentStatefile({
      parent,
    });

    console.log(`Signed URI: ${response.signedUri}`);
  } catch (err) {
    console.error(
      `error: Failed to export deployment statefile for project=${projectId}, location=${locationId}, deployment=${deploymentId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { exportDeploymentStatefile };
// [END infra-manager_v1_config_export_deployment_statefile]