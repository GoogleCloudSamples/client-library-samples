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

// [START dataproc_v1_jobcontroller_job_cancel]
'use strict';

const {JobControllerClient} = require('@google-cloud/dataproc');

/**
 * Cancels an active Dataproc job in a specified project and region.
 *
 * @param {string} projectId - The ID of the Google Cloud project that the job belongs to (for example, 'example-project-id').
 * @param {string} region - The Dataproc region where the job is running (for example, 'us-central1').
 * @param {string} jobId - The ID of the Dataproc job to cancel (for example, 'job-1234abcd').
 */
async function cancelJob(projectId, region, jobId) {
  const clientOptions =
    region === 'global'
      ? {}
      : {apiEndpoint: `${region}-dataproc.googleapis.com`};
  const client = new JobControllerClient(clientOptions);

  try {
    const request = {
      projectId,
      region,
      jobId,
    };

    const [job] = await client.cancelJob(request);
    console.log(`Job ${job.reference.jobId} cancelled successfully.`);
    console.log(`Current state: ${job.status.state}`);
  } catch (err) {
    console.error(
      `error: Failed to cancel job ${jobId} in project ${projectId}, region ${region}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {cancelJob};
// [END dataproc_v1_jobcontroller_job_cancel]