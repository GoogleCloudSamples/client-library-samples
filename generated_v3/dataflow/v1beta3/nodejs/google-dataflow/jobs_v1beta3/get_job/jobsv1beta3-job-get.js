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

// [START dataflow_v1beta3_jobsv1beta3_job_get]

const {JobsV1Beta3Client} = require('@google-cloud/dataflow');
const {status} = require('@grpc/grpc-js');

const client = new JobsV1Beta3Client();

/**
 * Use the getJob method
 *
 * @param {string} projectId - The ID of the Google Cloud project that the job belongs to.
 * @param {string} locationId - The Google Cloud region where the Dataflow job is running.
 * @param {string} jobId - The server-generated ID of the Dataflow job.
 */
async function getJob(projectId, locationId, jobId) {
  try {
    const request = {
      projectId,
      location: locationId,
      jobId,
      view: 'JOB_VIEW_SUMMARY',
    };

    const [response] = await client.getJob(request);
    console.log(`Job ID: ${response.id}`);
    console.log(`Job Name: ${response.name}`);
    console.log(`Job Type: ${response.type}`);
    console.log(`Current State: ${response.currentState}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetJob request failed for job ${jobId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END dataflow_v1beta3_jobsv1beta3_job_get]

module.exports = { getJob };