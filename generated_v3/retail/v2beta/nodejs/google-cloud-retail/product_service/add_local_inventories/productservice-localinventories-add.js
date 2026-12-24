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

// [START retail_v2beta_productservice_add_local_inventories]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the addLocalInventories method
 *
 * @param {string} productId - The caller-assigned ID of an existing Product to update.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, which must be 'global' for the Retail service.
 */
async function addLocalInventories(productId, projectId, locationId) {
  try {
    const product = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/default_branch/products/${productId}`;
    const localInventories = [
      {
        placeId: 'store1',
        priceInfo: {
          price: 29.99,
          currencyCode: 'USD',
        },
        fulfillmentTypes: ['pickup-in-store'],
      },
    ];

    const request = {
      product,
      localInventories,
    };

    // Initiates the long-running operation to add local inventories
    const [operation] = await client.addLocalInventories(request);
    // Waits for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Successfully added local inventories to product: ${product}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the product exists and the product ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: AddLocalInventories request failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END retail_v2beta_productservice_add_local_inventories]

module.exports = { addLocalInventories };