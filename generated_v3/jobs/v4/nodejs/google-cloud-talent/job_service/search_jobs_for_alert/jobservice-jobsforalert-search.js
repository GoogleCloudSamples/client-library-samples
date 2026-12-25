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

// [START jobs_v4_jobservice_jobsforalert_search]

const {JobServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new JobServiceClient();

/**
 * Use the searchJobsForAlert method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant under which to search jobs.
 */
async function searchJobsForAlert(projectId, tenantId) {
  try {
    const requestMetadata = {
      domain: 'jobs.sample.com',
      sessionId: 'session1234',
      userId: 'user1234',
    };
    const parent = `projects/${projectId}/tenants/${tenantId}`;

    const request = {
      parent,
      requestMetadata,
      jobQuery: {
        query: 'Software Engineer',
      },
    };

    const [response] = await client.searchJobsForAlert(request);
    console.log(`Found matching jobs: ${response.matchingJobs ? response.matchingJobs.length : 0}`);
    if (response.matchingJobs) {
      for (const matchingJob of response.matchingJobs) {
        console.log(`Matching job: ${matchingJob.job ? matchingJob.job.name : 'Unknown'}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the tenant exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: SearchJobsForAlert request failed for tenant ${tenantId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4_jobservice_jobsforalert_search]

module.exports = { searchJobsForAlert };