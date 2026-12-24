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

// [START infra-manager_v1_config_revisions_list]
'use strict';

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Use the listRevisions method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} deploymentId - The user-specified ID of the Deployment whose revisions to list (for example, 'example-deployment-id').
 */
async function listRevisions(projectId, locationId, deploymentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/deployments/${deploymentId}`;
    const request = {
      parent,
    };

    const [revisions] = await client.listRevisions(request);
    for (const revision of revisions) {
      console.log(`Revision: ${revision.name}`);
      console.log(`State: ${revision.state}`);
      console.log(`Action: ${revision.action}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Deployment not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`API error occurred: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listRevisions };
// [END infra-manager_v1_config_revisions_list]