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

// [START clouddeploy_v1_clouddeploy_rollouts_list]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Lists rollouts for a Cloud Deploy release.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Cloud Deploy resources reside (for example, 'us-central1').
 * @param {string} deliveryPipelineId - The ID of the Cloud Deploy DeliveryPipeline.
 * @param {string} releaseId - The ID of the Cloud Deploy Release whose rollouts are listed.
 */
async function listRollouts(projectId, locationId, deliveryPipelineId, releaseId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/deliveryPipelines/${deliveryPipelineId}/releases/${releaseId}`;
    const request = {
      parent,
    };

    const [rollouts] = await client.listRollouts(request);
    for (const rollout of rollouts) {
      console.log(`Rollout name: ${rollout.name}`);
      console.log(`Rollout state: ${rollout.state}`);
      console.log(`Target ID: ${rollout.targetId}`);
    }
  } catch (err) {
    if (
      err.code === status.NOT_FOUND ||
      err.code === status.PERMISSION_DENIED ||
      err.code === status.INVALID_ARGUMENT
    ) {
      console.error(
        `error: failed to list rollouts for project=${projectId} location=${locationId} deliveryPipeline=${deliveryPipelineId} release=${releaseId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { listRollouts };
// [END clouddeploy_v1_clouddeploy_rollouts_list]