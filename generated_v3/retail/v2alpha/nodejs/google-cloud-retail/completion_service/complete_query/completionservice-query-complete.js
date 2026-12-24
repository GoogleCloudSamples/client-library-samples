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

// [START retail_v2alpha_completionservice_complete_query]

const {CompletionServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CompletionServiceClient();

/**
 * Use the completeQuery method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or 'global').
 * @param {string} catalogId - The Retail catalog ID.
 */
async function completeQuery(projectId, locationId, catalogId) {
  try {
    const catalog = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;
    const query = 'hoodie';

    const request = {
      catalog,
      query,
    };

    const [response] = await client.completeQuery(request);

    console.log(`Retrieved ${response.completionResults ? response.completionResults.length : 0} suggestions.`);
    if (response.completionResults) {
      for (const result of response.completionResults) {
        console.log(`Suggestion: ${result.suggestion}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CompleteQuery request failed for catalog ${catalogId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_completionservice_complete_query]

module.exports = { completeQuery };