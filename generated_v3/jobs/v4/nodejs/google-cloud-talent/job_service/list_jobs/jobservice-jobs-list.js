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

// [START jobs_v4_jobservice_jobs_list]

const {JobServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new JobServiceClient();

/**
 * Lists jobs for a specific company under a tenant.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The tenant ID.
 * @param {string} companyId - The company ID.
 */
async function listJobs(projectId, tenantId, companyId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const filter = `companyName="projects/${projectId}/tenants/${tenantId}/companies/${companyId}"`;
    const request = {
      parent,
      filter,
    };

    const [jobs] = await client.listJobs(request);
    for (const job of jobs) {
      console.log(`Job name: ${job.name}`);
      console.log(`Job title: ${job.title}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the tenant and company exist and the identifiers are correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListJobs request failed for company ${companyId} in tenant ${tenantId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END jobs_v4_jobservice_jobs_list]

module.exports = { listJobs };