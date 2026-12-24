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

// [START jobs_v4beta1_completion_complete_query]

const {CompletionClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new CompletionClient();

/**
 * Performs completion search on query keywords within a tenant.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The client- or server-assigned ID of the tenant.
 */
async function completeQuery(projectId, tenantId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const pageSize = 5;
    const query = 'soft';

    const request = {
      tenant: parent,
      parent,
      pageSize,
      query,
    };

    const [response] = await client.completeQuery(request);
    for (const result of response.completionResults || []) {
      console.log(`Suggestion: ${result.suggestion}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the tenant exists and the IDs are correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: CompleteQuery request failed for tenant ${tenantId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END jobs_v4beta1_completion_complete_query]

module.exports = { completeQuery };