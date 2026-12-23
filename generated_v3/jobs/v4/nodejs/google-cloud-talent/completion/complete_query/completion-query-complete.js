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

// [START jobs_v4_completion_complete_query]

const {CompletionClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new CompletionClient();

/**
 * Completes the specified prefix query for tenant-scoped jobs.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The server-generated ID of the tenant, retrieved from an existing tenant resource.
 */
async function completeQuery(projectId, tenantId) {
  try {
    const pageSize = 5;
    const query = 'Google';
    const tenant = `projects/${projectId}/tenants/${tenantId}`;

    const request = {
      tenant,
      query,
      pageSize,
    };

    const [response] = await client.completeQuery(request);

    if (response.completionResults && response.completionResults.length > 0) {
      for (const result of response.completionResults) {
        console.log(`Suggestion: ${result.suggestion}`);
      }
    } else {
      console.log('No completion results returned.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CompleteQuery request failed for tenant ${tenantId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4_completion_complete_query]

module.exports = { completeQuery };