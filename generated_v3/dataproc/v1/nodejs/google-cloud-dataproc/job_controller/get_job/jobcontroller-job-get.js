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

// [START dataproc_v1_jobcontroller_job_get]
'use strict';

const {JobControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a Dataproc job resource.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} region - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} jobId - The ID of the Dataproc job (for example, 'job-123'). Sourced from an existing job submitted via SubmitJob or listed via ListJobs.
 */
async function getJob(projectId, region, jobId) {
  const clientOptions =
    region && region !== 'global'
      ? {apiEndpoint: `${region}-dataproc.googleapis.com`}
      : {};
  const client = new JobControllerClient(clientOptions);

  try {
    const request = {
      projectId,
      region,
      jobId,
    };

    const [job] = await client.getJob(request);

    console.log(`Job ID: ${job.reference.jobId}`);
    console.log(`Status: ${job.status.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Dataproc job ${jobId} not found in project ${projectId}, region ${region}: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied accessing Dataproc job ${jobId} in project ${projectId}, region ${region}: ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to get Dataproc job ${jobId} in project ${projectId}, region ${region}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getJob };
// [END dataproc_v1_jobcontroller_job_get]