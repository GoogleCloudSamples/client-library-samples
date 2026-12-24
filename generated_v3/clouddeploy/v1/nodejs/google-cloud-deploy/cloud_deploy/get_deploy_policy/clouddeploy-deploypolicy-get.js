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

// [START clouddeploy_v1_clouddeploy_deploypolicy_get]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Retrieves an existing Google Cloud Deploy policy.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} deployPolicyId - The ID of the deploy policy to retrieve. Must match regex `[a-z]([a-z0-9-]{0,61}[a-z0-9])?`.
 * @param {string} locationId - The Google Cloud region ID where the deploy policy is defined (for example, 'us-central1').
 */
async function getDeployPolicy(projectId, deployPolicyId, locationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/deployPolicies/${deployPolicyId}`;

    const request = {
      name,
    };

    const [deployPolicy] = await client.getDeployPolicy(request);

    console.log(`Deploy policy name: ${deployPolicy.name}`);
    if (deployPolicy.createTime && deployPolicy.createTime.seconds) {
      const createdAt = new Date(Number(deployPolicy.createTime.seconds) * 1000).toISOString();
      console.log(`Creation date: ${createdAt}`);
    }
    console.log(`Description: ${deployPolicy.description}`);
    console.log(`Suspended: ${deployPolicy.suspended}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: deploy policy not found (projectId=${projectId}, locationId=${locationId}, deployPolicyId=${deployPolicyId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied getting deploy policy (projectId=${projectId}, locationId=${locationId}, deployPolicyId=${deployPolicyId}): ${err.message}`);
    } else {
      console.error(`error: failed to retrieve deploy policy (projectId=${projectId}, locationId=${locationId}, deployPolicyId=${deployPolicyId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getDeployPolicy };
// [END clouddeploy_v1_clouddeploy_deploypolicy_get]