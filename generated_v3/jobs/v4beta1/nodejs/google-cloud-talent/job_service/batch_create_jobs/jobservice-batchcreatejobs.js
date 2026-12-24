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

// [START jobs_v4beta1_jobservice_jobs_batchcreate]

const {JobServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new JobServiceClient();

/**
 * Use the batchCreateJobs method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant.
 * @param {string} companyId - The ID of the company listing the job.
 */
async function batchCreateJobs(projectId, tenantId, companyId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const jobs = [
      {
        company: `projects/${projectId}/tenants/${tenantId}/companies/${companyId}`,
        requisitionId: 'job_requisition_1',
        title: 'Software Engineer',
        description: 'Job description for Software Engineer',
      },
    ];

    const request = {
      parent,
      jobs,
    };

    const [operation] = await client.batchCreateJobs(request);
    const [response] = await operation.promise();

    console.log('Batch create jobs completed successfully.');
    for (const result of response.jobResults || []) {
      if (result.job) {
        console.log(`Created job: ${result.job.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the job requisition ID is unique: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchCreateJobs request failed for company ${companyId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4beta1_jobservice_jobs_batchcreate]

module.exports = { batchCreateJobs };