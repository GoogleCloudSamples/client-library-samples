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

// [START jobs_v4beta1_jobservice_jobs_search]

const {JobServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new JobServiceClient();

/**
 * Use the searchJobs method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant to search jobs within. Typically retrieved from an existing tenant resource.
 */
async function searchJobs(projectId, tenantId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const requestMetadata = {
      domain: 'careers.sample.com',
      sessionId: 'session_12345',
      userId: 'user_12345',
    };
    const jobQuery = {
      query: 'software engineer',
    };

    const request = {
      parent,
      requestMetadata,
      jobQuery,
    };

    const [response] = await client.searchJobs(request);

    console.log('Search completed successfully.');
    if (response.matchingJobs && response.matchingJobs.length > 0) {
      for (const matchingJob of response.matchingJobs) {
        console.log(`Found job: ${matchingJob.job?.name} - ${matchingJob.job?.title}`);
      }
    } else {
      console.log('No matching jobs found.');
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

// [END jobs_v4beta1_jobservice_jobs_search]

module.exports = { searchJobs };