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

// [START jobs_v4beta1_jobservice_jobs_batchdelete]

const {v4beta1} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new v4beta1.JobServiceClient();

/**
 * Deletes jobs matching the specified filter criteria in a batch.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant. Read from an existing tenant.
 * @param {string} companyId - The ID of the company associated with the jobs to delete. Read from an existing company.
 * @param {string} requisitionId - The client-allocated requisition ID of the jobs to delete.
 */
async function batchDeleteJobs(projectId, tenantId, companyId, requisitionId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const filter = `companyName = "projects/${projectId}/tenants/${tenantId}/companies/${companyId}" AND requisitionId = "${requisitionId}"`;

    const request = {
      parent,
      filter,
    };

    await client.batchDeleteJobs(request);
    console.log('Batch delete jobs operation completed.');
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the tenant exists and the IDs are correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check the filter syntax and parameter formatting: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchDeleteJobs request failed for company ${companyId} and requisition ${requisitionId} in tenant ${tenantId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4beta1_jobservice_jobs_batchdelete]

module.exports = {batchDeleteJobs};