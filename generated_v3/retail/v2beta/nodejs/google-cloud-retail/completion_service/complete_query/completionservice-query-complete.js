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

// [START retail_v2beta_completionservice_complete_query]

const {CompletionServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CompletionServiceClient();

/**
 * Use the completeQuery method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} catalogId - The Retail catalog ID (for example, 'default_catalog').
 */
async function completeQuery(projectId, locationId, catalogId) {
  try {
    const query = 'hoodie';
    const catalog = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;

    const request = {
      catalog,
      query,
    };

    const [response] = await client.completeQuery(request);

    if (response.completionResults && response.completionResults.length > 0) {
      for (const result of response.completionResults) {
        console.log(`Suggestion: ${result.suggestion}`);
      }
    } else {
      console.log('No completion suggestions found.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CompleteQuery request failed for catalog ${catalogId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_completionservice_complete_query]

module.exports = { completeQuery };