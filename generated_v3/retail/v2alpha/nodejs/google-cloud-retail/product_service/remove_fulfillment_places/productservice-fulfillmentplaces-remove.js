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

// [START retail_v2alpha_productservice_remove_fulfillment_places]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the removeFulfillmentPlaces method
 *
 * @param {string} productId - The caller-assigned ID of the product from which to remove fulfillment places.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 */
async function removeFulfillmentPlaces(productId, projectId, locationId) {
  try {
    const type = 'pickup-in-store';
    const product = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/default_branch/products/${productId}`;
    const placeIds = ['store0'];

    const request = {
      product,
      type,
      placeIds,
    };

    // RemoveFulfillmentPlaces is a long-running operation.
    const [operation] = await client.removeFulfillmentPlaces(request);
    const [response] = await operation.promise();

    console.log(`Removed fulfillment places for product: ${product}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: RemoveFulfillmentPlaces request failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_productservice_remove_fulfillment_places]

module.exports = { removeFulfillmentPlaces };