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

// [START jobs_v4beta1_jobservice_jobsforalert_search]

const {JobServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new JobServiceClient();

/**
 * Use the searchJobsForAlert method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant. Sourced from an existing Tenant resource or caller-specified.
 */
async function searchJobsForAlert(projectId, tenantId) {
  try {
    const requestMetadata = {
      domain: 'www.example.com',
      sessionId: 'example-session-id',
      userId: 'example-user-id',
    };
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const jobQuery = {
      query: 'engineer',
    };

    const request = {
      parent,
      requestMetadata,
      jobQuery,
    };

    const [response] = await client.searchJobsForAlert(request);

    console.log(`Found ${(response.matchingJobs || []).length} matching jobs:`);
    if (response.matchingJobs) {
      for (const matchingJob of response.matchingJobs) {
        if (matchingJob.job) {
          console.log(`Job: ${matchingJob.job.name} - ${matchingJob.job.title}`);
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the tenant exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the query parameters are formatted correctly: ${err.message}`
      );
    } else {
      console.error(
        `Error: searchJobsForAlert request failed for tenant ${tenantId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4beta1_jobservice_jobsforalert_search]

module.exports = { searchJobsForAlert };