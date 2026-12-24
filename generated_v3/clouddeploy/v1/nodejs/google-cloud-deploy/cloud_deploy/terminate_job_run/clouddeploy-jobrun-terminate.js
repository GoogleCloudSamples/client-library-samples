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

// [START clouddeploy_v1_clouddeploy_terminate_job_run]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Terminates an in-progress Cloud Deploy job run.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Cloud Deploy resource (for example, 'us-central1').
 * @param {string} deliveryPipelineId - The caller-chosen ID of the DeliveryPipeline (for example, 'example-pipeline').
 * @param {string} releaseId - The caller-chosen ID of the Release (for example, 'example-release').
 * @param {string} rolloutId - The caller-chosen ID of the Rollout (for example, 'example-rollout').
 * @param {string} jobRunId - The server-generated ID (UUID) of the JobRun to terminate.
 */
async function terminateJobRun(projectId, locationId, deliveryPipelineId, releaseId, rolloutId, jobRunId) {
  const name = `projects/${projectId}/locations/${locationId}/deliveryPipelines/${deliveryPipelineId}/releases/${releaseId}/rollouts/${rolloutId}/jobRuns/${jobRunId}`;
  const request = {
    name,
  };

  try {
    const [response] = await client.terminateJobRun(request);
    console.log(`Terminated job run: ${name}`);
    void response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: job run not found (${name}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: job run is not in a terminable state (${name}): ${err.message}`);
    } else {
      console.error(`error: terminating job run (${name}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { terminateJobRun };
// [END clouddeploy_v1_clouddeploy_terminate_job_run]