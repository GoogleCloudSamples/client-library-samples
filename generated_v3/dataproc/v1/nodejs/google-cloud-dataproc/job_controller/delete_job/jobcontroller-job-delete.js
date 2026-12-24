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

// [START dataproc_v1_jobcontroller_job_delete]
'use strict';

const {JobControllerClient} = require('@google-cloud/dataproc');

/**
 * Deletes a Dataproc job in a terminal state.
 *
 * @param {string} projectId - The Google Cloud project ID from which the job is deleted.
 * @param {string} region - The Dataproc region where the job is located (for example, 'us-central1').
 * @param {string} jobId - The ID of the Dataproc job to delete.
 */
async function deleteJob(projectId, region, jobId) {
  const client = new JobControllerClient({
    apiEndpoint: `${region}-dataproc.googleapis.com`,
  });

  try {
    const request = {
      projectId,
      region,
      jobId,
    };

    // Delete the Dataproc job once it reaches a terminal state.
    await client.deleteJob(request);
    console.log(`Job ${jobId} deleted successfully.`);
  } catch (err) {
    console.error(
      `error: deleting job ${jobId} in project ${projectId} region ${region}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteJob };
// [END dataproc_v1_jobcontroller_job_delete]