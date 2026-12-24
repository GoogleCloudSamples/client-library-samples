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

// [START retail_v2_catalogservice_completionconfig_update]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the updateCompletionConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location of the catalog. The default location is 'global'.
 * @param {string} catalogId - The Retail catalog ID. The default catalog is 'default_catalog'.
 */
async function updateCompletionConfig(projectId, locationId, catalogId) {
  try {
    const completionConfig = {
      name: `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/completionConfig`,
      matchingOrder: 'out-of-order',
    };
    const updateMask = {
      paths: ['matching_order'],
    };

    const [response] = await client.updateCompletionConfig({
      completionConfig,
      updateMask,
    });

    console.log(`Updated completion config: ${response.name}`);
    console.log(`Matching order: ${response.matchingOrder}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog and completion config exist and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the update parameters and field masks are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateCompletionConfig request failed for catalog ${catalogId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_catalogservice_completionconfig_update]

module.exports = { updateCompletionConfig };