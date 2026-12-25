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

// [START clouddeploy_v1_clouddeploy_jobruns_list]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Lists job runs for a Cloud Deploy rollout.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the delivery pipeline and rollout are located (for example, 'us-central1').
 * @param {string} deliveryPipelineId - The caller-chosen ID of the delivery pipeline.
 * @param {string} releaseId - The caller-chosen ID of the release within the delivery pipeline.
 * @param {string} rolloutId - The caller-chosen ID of the rollout whose job runs are to be listed.
 */
async function listJobRuns(projectId, locationId, deliveryPipelineId, releaseId, rolloutId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/deliveryPipelines/${deliveryPipelineId}/releases/${releaseId}/rollouts/${rolloutId}`;

    const request = {
      parent,
    };

    const [jobRuns] = await client.listJobRuns(request);

    console.log(`Retrieved ${jobRuns.length} job run(s) for rollout: ${rolloutId}`);
    for (const jobRun of jobRuns) {
      console.log(`Job Run Name: ${jobRun.name}`);
      console.log(`State: ${jobRun.state}`);
      console.log(`Job ID: ${jobRun.jobId}`);
      console.log(`Phase ID: ${jobRun.phaseId}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId} location=${locationId} pipeline=${deliveryPipelineId} release=${releaseId} rollout=${rolloutId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId} location=${locationId} pipeline=${deliveryPipelineId} release=${releaseId} rollout=${rolloutId}: ${err.message}`);
    } else {
      console.error(`error: failed to list job runs for project=${projectId} location=${locationId} pipeline=${deliveryPipelineId} release=${releaseId} rollout=${rolloutId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listJobRuns };
// [END clouddeploy_v1_clouddeploy_jobruns_list]