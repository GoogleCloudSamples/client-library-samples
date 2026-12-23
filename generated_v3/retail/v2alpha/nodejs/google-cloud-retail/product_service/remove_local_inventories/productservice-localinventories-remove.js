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

// [START retail_v2alpha_productservice_remove_local_inventories]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the removeLocalInventories method
 *
 * @param {string} productId - The caller-chosen or existing Product identifier to remove local inventories from.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID for the Retail catalog, which must be 'global'.
 */
async function removeLocalInventories(productId, projectId, locationId) {
  try {
    const placeIds = ['example-store-1'];
    const product = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/default_branch/products/${productId}`;

    const request = {
      product,
      placeIds,
    };

    // RemoveLocalInventories returns a long-running operation
    const [operation] = await client.removeLocalInventories(request);
    await operation.promise();

    console.log(`Removed local inventories from product: ${product}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the product exists and the product ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: RemoveLocalInventories request failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_productservice_remove_local_inventories]

module.exports = { removeLocalInventories };