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

// [START vision_v1p4beta1_productsearch_productsets_list]

const {ProductSearchClient} = require('@google-cloud/vision');
const {status} = require('@grpc/grpc-js');

const client = new ProductSearchClient();

/**
 * Lists product sets in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 */
async function listProductSets(projectId, locationId) {
  try {
    const parent = client.locationPath(projectId, locationId);
    const request = {
      parent,
    };

    const [productSets] = await client.listProductSets(request);
    for (const productSet of productSets) {
      console.log(`Product set name: ${productSet.name}`);
      console.log(`Product set display name: ${productSet.displayName}`);
    }
    if (productSets.length === 0) {
      console.log('No product sets found.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent location exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that the active credentials have permission to list resources: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListProductSets request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vision_v1p4beta1_productsearch_productsets_list]

module.exports = { listProductSets };