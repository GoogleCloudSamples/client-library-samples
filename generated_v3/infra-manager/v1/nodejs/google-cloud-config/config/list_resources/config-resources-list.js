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

// [START infra-manager_v1_config_resources_list]
'use strict';

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Lists resources in a deployment revision.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} deploymentId - ID of the Deployment (for example, 'example-deployment-id')
 * @param {string} revisionId - ID of the Revision (for example, 'example-revision-id')
 */
async function listResources(projectId, locationId, deploymentId, revisionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/deployments/${deploymentId}/revisions/${revisionId}`;

    const [resources] = await client.listResources({parent});

    for (const resource of resources) {
      console.log(`Resource intent: ${resource.intent}`);
      console.log(`Resource name: ${resource.name}`);
      console.log(`Resource state: ${resource.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Revision not found for project=${projectId}, location=${locationId}, deployment=${deploymentId}, revision=${revisionId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, location=${locationId}, deployment=${deploymentId}, revision=${revisionId}: ${err.message}`);
    } else {
      console.error(`error: Failed to list resources for project=${projectId}, location=${locationId}, deployment=${deploymentId}, revision=${revisionId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listResources };
// [END infra-manager_v1_config_resources_list]