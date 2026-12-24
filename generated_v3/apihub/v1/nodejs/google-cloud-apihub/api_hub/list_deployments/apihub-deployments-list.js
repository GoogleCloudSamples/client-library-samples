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

// [START apihub_v1_apihub_deployments_list]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Lists deployments in Google Cloud API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the API Hub instance is hosted (for example, 'global' or 'us-central1').
 */
async function listDeployments(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [deployments] = await client.listDeployments(request);

    console.log(`Deployments in ${parent}:`);
    for (const deployment of deployments) {
      console.log(`- Name: ${deployment.name}`);
      console.log(`  Display Name: ${deployment.displayName}`);
      if (deployment.createTime && deployment.createTime.seconds) {
        const createdAt = new Date(Number(deployment.createTime.seconds) * 1000).toISOString();
        console.log(`  Create Time: ${createdAt}`);
      }
      console.log(`  Resource URI: ${deployment.resourceUri}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied in project ${projectId}, location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to list deployments in project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listDeployments };
// [END apihub_v1_apihub_deployments_list]