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

// [START clouddeploy_v1_clouddeploy_retry_job]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Retries a failed job in a Cloud Deploy rollout phase.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} deliveryPipelineId - ID of the DeliveryPipeline (for example, 'example-deliverypipeline-id')
 * @param {string} releaseId - ID of the Release (for example, 'example-release-id')
 * @param {string} rolloutId - ID of the Rollout (for example, 'example-rollout-id')
 * @param {string} phaseId - ID of the Phase (for example, 'example-phase-id')
 * @param {string} jobId - ID of the Job (for example, 'example-job-id')
 */
async function retryJob(projectId, locationId, deliveryPipelineId, releaseId, rolloutId, phaseId, jobId) {
  try {
    const rollout = `projects/${projectId}/locations/${locationId}/deliveryPipelines/${deliveryPipelineId}/releases/${releaseId}/rollouts/${rolloutId}`;

    const request = {
      rollout,
      phaseId,
      jobId,
    };

    await client.retryJob(request);
    console.log(`Successfully retried job ${jobId} in phase ${phaseId} for rollout ${rolloutId}.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: rollout, phase, or job not found (project=${projectId}, location=${locationId}, deliveryPipeline=${deliveryPipelineId}, release=${releaseId}, rollout=${rolloutId}, phase=${phaseId}, job=${jobId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: condition not met to retry job (project=${projectId}, location=${locationId}, deliveryPipeline=${deliveryPipelineId}, release=${releaseId}, rollout=${rolloutId}, phase=${phaseId}, job=${jobId}): ${err.message}`);
    } else {
      console.error(`error: failed to retry job (project=${projectId}, location=${locationId}, deliveryPipeline=${deliveryPipelineId}, release=${releaseId}, rollout=${rolloutId}, phase=${phaseId}, job=${jobId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { retryJob };
// [END clouddeploy_v1_clouddeploy_retry_job]