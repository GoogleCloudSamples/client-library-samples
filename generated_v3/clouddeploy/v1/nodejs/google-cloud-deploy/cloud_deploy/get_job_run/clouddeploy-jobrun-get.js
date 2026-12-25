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

// [START clouddeploy_v1_clouddeploy_jobrun_get]
'use strict';

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Use the getJobRun method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} deliveryPipelineId - The caller-chosen ID of the Cloud Deploy delivery pipeline.
 * @param {string} releaseId - The caller-chosen ID of the Cloud Deploy release.
 * @param {string} jobRunId - The server-generated ID or UUID of the JobRun, typically captured from a Rollout's phases or a ListJobRuns call.
 * @param {string} rolloutId - The caller-chosen ID of the Cloud Deploy rollout.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 */
async function getJobRun(projectId, deliveryPipelineId, releaseId, jobRunId, rolloutId, locationId) {
  try {
    const name = client.jobRunPath(
      projectId,
      locationId,
      deliveryPipelineId,
      releaseId,
      rolloutId,
      jobRunId
    );

    const [jobRun] = await client.getJobRun({name});

    console.log(`Retrieved JobRun: ${jobRun.name}`);
    console.log(`State: ${jobRun.state}`);
    return jobRun;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`JobRun not found: ${err.message}`);
    } else {
      console.error(`Failed to retrieve JobRun: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getJobRun };
// [END clouddeploy_v1_clouddeploy_jobrun_get]