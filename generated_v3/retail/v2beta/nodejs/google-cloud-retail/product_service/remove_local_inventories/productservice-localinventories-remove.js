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

// [START retail_v2beta_productservice_remove_local_inventories]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the removeLocalInventories method
 *
 * @param {string} productId - ID of the target Product.
 * @param {string} projectId - Google Cloud Project ID.
 * @param {string} locationId - The location ID for the Retail service. The Retail API requires 'global'.
 */
async function removeLocalInventories(productId, projectId, locationId) {
  try {
    const product = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/default_branch/products/${productId}`;
    const placeIds = ['example-store-1'];

    const request = {
      product,
      placeIds,
    };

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
        `Error: RemoveLocalInventories failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_productservice_remove_local_inventories]

module.exports = { removeLocalInventories };