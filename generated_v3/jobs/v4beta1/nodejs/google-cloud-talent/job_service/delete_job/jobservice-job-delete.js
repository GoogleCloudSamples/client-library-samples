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

// [START jobs_v4beta1_jobservice_job_delete]

const {JobServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new JobServiceClient();

/**
 * Use the deleteJob method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The server-generated ID of the tenant. Read this value from a previous CreateTenant or ListTenants response, or use an existing tenant.
 * @param {string} jobId - The server-generated ID of the job to delete. Read this value from a previous CreateJob or ListJobs response.
 */
async function deleteJob(projectId, tenantId, jobId) {
  try {
    const name = `projects/${projectId}/tenants/${tenantId}/jobs/${jobId}`;
    const request = {
      name,
    };

    await client.deleteJob(request);
    console.log(`Deleted job: ${jobId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteJob request failed for job ${jobId} in tenant ${tenantId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4beta1_jobservice_job_delete]

module.exports = { deleteJob };