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

// [START clouddeploy_v1_clouddeploy_rollback_target]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');

const client = new CloudDeployClient();

/**
 * Rolls back a target in a Cloud Deploy delivery pipeline.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} targetId - The ID of the Target being rolled back (for example, 'example-target').
 * @param {string} rolloutId - The client-specified ID of the rollback Rollout to create (for example, 'example-rollback-rollout'). Must match '[a-z]([a-z0-9-]{0,61}[a-z0-9])?'.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} deliveryPipelineId - The ID of the DeliveryPipeline (for example, 'example-pipeline').
 */
async function rollbackTarget(projectId, targetId, rolloutId, locationId, deliveryPipelineId) {
  try {
    const name = client.deliveryPipelinePath(
      projectId,
      locationId,
      deliveryPipelineId
    );

    const request = {
      name,
      targetId,
      rolloutId,
    };

    const [response] = await client.rollbackTarget(request);
    const rollout = response.rollbackConfig && response.rollbackConfig.rollout;
    if (rollout && rollout.name) {
      console.log(`Rollback rollout initiated: ${rollout.name}`);
      if (rollout.state !== undefined) {
        console.log(`Rollout state: ${rollout.state}`);
      }
      if (rollout.targetId) {
        console.log(`Target ID: ${rollout.targetId}`);
      }
    }
  } catch (err) {
    console.error(
      `error: Failed to roll back target ${targetId} in pipeline ${deliveryPipelineId} (project=${projectId}, location=${locationId}, rollout=${rolloutId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { rollbackTarget };
// [END clouddeploy_v1_clouddeploy_rollback_target]