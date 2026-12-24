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

// [START retail_v2_productservice_add_fulfillment_places]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the addFulfillmentPlaces method
 *
 * @param {string} productId - The ID of the Retail Product.
 * @param {string} projectId - Google Cloud Project ID.
 * @param {string} locationId - The location for the catalog. For Cloud Retail, this is typically 'global'.
 */
async function addFulfillmentPlaces(productId, projectId, locationId) {
  try {
    const product = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/default_branch/products/${productId}`;
    const type = 'pickup-in-store';
    const placeIds = ['store0', 'store1'];

    const request = {
      product,
      type,
      placeIds,
    };

    const [operation] = await client.addFulfillmentPlaces(request);
    await operation.promise();

    console.log(`Added fulfillment places to product: ${product}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: AddFulfillmentPlaces request failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_productservice_add_fulfillment_places]

module.exports = { addFulfillmentPlaces };