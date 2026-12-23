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

// [START retail_v2beta_productservice_product_update]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Updates a product in the retail catalog.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location of the retail catalog, typically 'global'.
 * @param {string} catalogId - The retail catalog ID, typically 'default_catalog'.
 * @param {string} branchId - The retail catalog branch ID, typically 'default_branch' or '0'.
 * @param {string} productId - The unique identifier of the product to update.
 */
async function updateProduct(projectId, locationId, catalogId, branchId, productId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/branches/${branchId}/products/${productId}`;
    const product = {
      name,
      title: 'Updated Product Title',
    };
    const updateMask = {
      paths: ['title'],
    };

    const request = {
      product,
      updateMask,
    };

    const [response] = await client.updateProduct(request);
    console.log(`Updated product: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: UpdateProduct request failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END retail_v2beta_productservice_product_update]

module.exports = { updateProduct };