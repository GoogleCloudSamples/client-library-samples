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

'use strict';

// [START clouddeploy_v1_clouddeploy_approve_rollout]

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Use the approveRollout method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the delivery pipeline and rollout reside.
 * @param {string} deliveryPipelineId - The caller-chosen identifier of the Cloud Deploy delivery pipeline.
 * @param {string} releaseId - The caller-chosen identifier of the Cloud Deploy release.
 * @param {string} rolloutId - The identifier of the Cloud Deploy rollout to approve.
 */
async function approveRollout(projectId, locationId, deliveryPipelineId, releaseId, rolloutId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/deliveryPipelines/${deliveryPipelineId}/releases/${releaseId}/rollouts/${rolloutId}`;
    const approved = true;

    const request = {
      name,
      approved,
    };

    const [response] = await client.approveRollout(request);
    console.log(`Approved rollout: ${name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the rollout is in a state eligible for approval: ${err.message}`
      );
    } else {
      console.error(
        `Error: ApproveRollout request failed for rollout ${rolloutId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END clouddeploy_v1_clouddeploy_approve_rollout]

module.exports = { approveRollout };