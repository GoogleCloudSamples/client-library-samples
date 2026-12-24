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

// [START infra-manager_v1_config_resource_get]
'use strict';

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Gets details about a Resource deployed by Infrastructure Manager.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} deploymentId - ID of the Deployment (for example, 'example-deployment-id')
 * @param {string} revisionId - ID of the Revision (for example, 'example-revision-id')
 * @param {string} resourceId - Server-generated ID of the actuated Resource within the revision (for example, 'example-resource-id')
 */
async function getResource(projectId, locationId, deploymentId, revisionId, resourceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/deployments/${deploymentId}/revisions/${revisionId}/resources/${resourceId}`;

    const request = {
      name,
    };

    const [resource] = await client.getResource(request);

    console.log(`Resource intent: ${resource.intent}`);
    console.log(`Resource name: ${resource.name}`);
    console.log(`Resource state: ${resource.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for project=${projectId} location=${locationId} deployment=${deploymentId} revision=${revisionId} resource=${resourceId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId} location=${locationId} deployment=${deploymentId} revision=${revisionId} resource=${resourceId}: ${err.message}`);
    } else {
      console.error(`error: getResource failed for project=${projectId} location=${locationId} deployment=${deploymentId} revision=${revisionId} resource=${resourceId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getResource };
// [END infra-manager_v1_config_resource_get]