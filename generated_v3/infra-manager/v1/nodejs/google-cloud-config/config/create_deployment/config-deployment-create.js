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

// [START infra-manager_v1_config_deployment_create]
'use strict';

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Use the createDeployment method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} deploymentId - A caller-chosen identifier for the deployment (for example, 'example-deployment-1'). Must contain only lowercase letters, digits, and hyphens, starting with a letter.
 * @param {string} serviceAccountId - The identifier or email of an existing service account to be used by Infra Manager when actuating resources (for example, 'deployment-runner@example-project-id.iam.gserviceaccount.com').
 */
async function createDeployment(projectId, locationId, deploymentId, serviceAccountId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const gitSource = {
      repo: 'https://github.com/GoogleCloudPlatform/cloud-foundation-fabric.git',
      directory: 'blueprints/cloud-operations/network-quota-monitoring',
      ref: 'main',
    };

    const deployment = {
      serviceAccount: serviceAccountId.startsWith('projects/')
        ? serviceAccountId
        : `projects/${projectId}/serviceAccounts/${serviceAccountId}`,
      terraformBlueprint: {
        gitSource,
      },
    };

    const request = {
      parent,
      deploymentId,
      deployment,
    };

    const [operation] = await client.createDeployment(request);
    const [response] = await operation.promise();

    console.log(`Deployment created: ${response.name}`);
    console.log(`Deployment state: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: deployment ${deploymentId} already exists in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied creating deployment ${deploymentId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: failed precondition creating deployment ${deploymentId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else {
      console.error(`error: createDeployment failed for ${deploymentId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createDeployment };
// [END infra-manager_v1_config_deployment_create]