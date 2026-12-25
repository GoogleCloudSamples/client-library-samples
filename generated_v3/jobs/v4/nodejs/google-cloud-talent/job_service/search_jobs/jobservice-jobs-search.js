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

// [START jobs_v4_jobservice_jobs_search]

const {JobServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new JobServiceClient();

/**
 * Searches for jobs matching a query within a tenant.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant.
 */
async function searchJobs(projectId, tenantId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const requestMetadata = {
      domain: 'example.com',
      sessionId: 'session-001',
      userId: 'user-001',
    };
    const jobQuery = {
      query: 'engineer',
    };

    const request = {
      parent,
      requestMetadata,
      jobQuery,
    };

    const [response] = await client.searchJobs(request);

    console.log(
      `Search completed. Found ${response.matchingJobs?.length || 0} matching jobs.`
    );
    for (const matchingJob of response.matchingJobs || []) {
      console.log(`Job title: ${matchingJob.job?.title}`);
      console.log(`Job resource name: ${matchingJob.job?.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: SearchJobs request failed for tenant ${tenantId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4_jobservice_jobs_search]

module.exports = { searchJobs };