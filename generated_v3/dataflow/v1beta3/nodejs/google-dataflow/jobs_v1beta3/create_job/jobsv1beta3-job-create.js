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

// [START dataflow_v1beta3_jobsv1beta3_job_create]
'use strict';

const {JobsV1Beta3Client} = require('@google-cloud/dataflow');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a Dataflow job in the specified Google Cloud region.
 *
 * @param {string} projectId - The ID of the Google Cloud project that the job belongs to.
 * @param {string} locationId - The regional endpoint that contains this job (for example, 'us-central1').
 */
async function createJob(projectId, locationId) {
  // Initialize the client using REST transport
  const client = new JobsV1Beta3Client({
    fallback: 'rest',
  });

  try {
    // Construct the Job specification for batch execution
    const job = {
      name: 'example-job',
      type: 'JOB_TYPE_BATCH',
      environment: {
        tempStoragePrefix: 'gs://example-bucket/temp',
        workerPools: [
          {
            kind: 'harness',
            numWorkers: 1,
          },
        ],
      },
    };

    const request = {
      projectId,
      location: locationId,
      job,
    };

    const [response] = await client.createJob(request);

    console.log(`Job created successfully with ID: ${response.id}`);
    console.log(`Current job state: ${response.currentState}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Job already exists: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid job specification provided: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing project ${projectId}: ${err.message}`);
    } else {
      console.error(`Failed to create job: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createJob };
// [END dataflow_v1beta3_jobsv1beta3_job_create]