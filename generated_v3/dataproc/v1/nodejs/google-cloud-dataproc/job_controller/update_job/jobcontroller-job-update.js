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

// [START dataproc_v1_jobcontroller_job_update]
'use strict';

const {JobControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Updates the labels of an existing Dataproc job.
 *
 * @param {string} jobId - The ID of the Dataproc job to update.
 * @param {string} projectId - The Google Cloud project ID that the Dataproc job belongs to.
 * @param {string} region - The Dataproc region in which the job is located (for example, 'us-central1').
 */
async function updateJob(jobId, projectId, region) {
  const client = new JobControllerClient({
    apiEndpoint: `${region}-dataproc.googleapis.com`,
  });

  try {
    // Dataproc UpdateJob only supports updating the 'labels' field.
    const updateMask = {
      paths: ['labels'],
    };
    const job = {
      labels: {
        env: 'staging',
      },
    };

    const request = {
      projectId,
      region,
      jobId,
      job,
      updateMask,
    };

    const [response] = await client.updateJob(request);
    console.log(`Job ID: ${response.reference?.jobId}`);
    console.log(`Labels: ${JSON.stringify(response.labels)}`);
    console.log(`State: ${response.status?.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Job not found (projectId=${projectId}, region=${region}, jobId=${jobId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument provided (projectId=${projectId}, region=${region}, jobId=${jobId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (projectId=${projectId}, region=${region}, jobId=${jobId}): ${err.message}`
      );
    } else {
      console.error(
        `error: API error updating job (projectId=${projectId}, region=${region}, jobId=${jobId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateJob };
// [END dataproc_v1_jobcontroller_job_update]