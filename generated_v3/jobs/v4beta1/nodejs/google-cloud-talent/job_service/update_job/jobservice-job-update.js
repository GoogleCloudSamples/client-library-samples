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

// [START jobs_v4beta1_jobservice_job_update]

const {JobServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new JobServiceClient();

/**
 * Use the updateJob method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The tenant ID of the job.
 * @param {string} jobId - The server-generated ID of the job to update.
 */
async function updateJob(projectId, tenantId, jobId) {
  try {
    const job = {
      name: `projects/${projectId}/tenants/${tenantId}/jobs/${jobId}`,
      description: 'Updated job description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      job,
      updateMask,
    };

    const [response] = await client.updateJob(request);
    console.log(`Updated job: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the resource exists and that the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateJob request failed for job ${jobId} in tenant ${tenantId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4beta1_jobservice_job_update]

module.exports = { updateJob };