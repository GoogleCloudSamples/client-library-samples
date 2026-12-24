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

// [START retail_v2alpha_productservice_product_delete]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the deleteProduct method
 *
 * @param {string} productId - The ID of the Product to delete.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location for the Retail catalog, typically 'global'.
 * @param {string} catalogId - The Retail catalog ID, typically 'default_catalog'.
 * @param {string} branchId - The Retail branch ID, typically 'default_branch' or '0'.
 */
async function deleteProduct(productId, projectId, locationId, catalogId, branchId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/branches/${branchId}/products/${productId}`;

    const request = {
      name,
    };

    await client.deleteProduct(request);
    console.log(`Deleted product: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteProduct request failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_productservice_product_delete]

module.exports = { deleteProduct };