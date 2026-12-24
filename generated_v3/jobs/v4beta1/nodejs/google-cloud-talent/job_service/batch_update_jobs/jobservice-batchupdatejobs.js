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

// [START jobs_v4beta1_jobservice_jobs_batchupdate]

const {JobServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new JobServiceClient();

/**
 * Use the batchUpdateJobs method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant.
 * @param {string} jobId - The server-generated ID of the job to update.
 */
async function batchUpdateJobs(projectId, tenantId, jobId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const jobs = [
      {
        name: `${parent}/jobs/${jobId}`,
        description: 'Updated job description with new responsibilities and requirements.',
      },
    ];
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      parent,
      jobs,
      updateMask,
    };

    const [operation] = await client.batchUpdateJobs(request);
    const [response] = await operation.promise();

    console.log('Batch update jobs operation completed successfully.');
    if (response.jobResults) {
      for (const result of response.jobResults) {
        if (result.job) {
          console.log(`Updated job: ${result.job.name}`);
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the tenant and job exist and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchUpdateJobs request failed for job ${jobId} in tenant ${tenantId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4beta1_jobservice_jobs_batchupdate]

module.exports = { batchUpdateJobs };