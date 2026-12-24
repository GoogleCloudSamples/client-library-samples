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

// [START jobs_v4_jobservice_job_create]

const {JobServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new JobServiceClient();

/**
 * Use the createJob method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant.
 * @param {string} companyId - The ID of the company listing the job.
 */
async function createJob(projectId, tenantId, companyId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const job = {
      company: `projects/${projectId}/tenants/${tenantId}/companies/${companyId}`,
      requisitionId: 'req123',
      title: 'Software Engineer',
      description: 'Job description for Software Engineer position.',
    };

    const request = {
      parent,
      job,
    };

    const [response] = await client.createJob(request);
    console.log(`Created job: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent tenant and company exist and that the IDs are correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the requisition ID is unique within the company: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateJob request failed for company ${companyId} in tenant ${tenantId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4_jobservice_job_create]

module.exports = { createJob };