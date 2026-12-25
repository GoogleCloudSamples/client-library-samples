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

// [START retail_v2alpha_catalogservice_completionconfig_get]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the getCompletionConfig method
 *
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} catalogId - The catalog ID (for example, 'default_catalog').
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getCompletionConfig(locationId, catalogId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/completionConfig`;

    const request = {
      name,
    };

    const [response] = await client.getCompletionConfig(request);
    console.log(`Completion config name: ${response.name}`);
    console.log(`Matching order: ${response.matchingOrder}`);
    console.log(`Max suggestions: ${response.maxSuggestions}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetCompletionConfig request failed for completion config in catalog ${catalogId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_catalogservice_completionconfig_get]

module.exports = { getCompletionConfig };