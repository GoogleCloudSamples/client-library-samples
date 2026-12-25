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

// [START retail_v2alpha_productservice_product_create]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the createProduct method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} productId - A caller-chosen unique identifier for the Product to create, up to 128 characters long.
 * @param {string} locationId - The Google Cloud location (typically 'global') for the Retail catalog.
 */
async function createProduct(projectId, productId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/default_branch`;
    const product = {
      title: 'Sample Product',
      type: 'PRIMARY',
      categories: ['Apparel > Shirts'],
    };

    const request = {
      parent,
      product,
      productId,
    };

    const [response] = await client.createProduct(request);
    console.log(`Created product: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the product ID is unique or retrieve the existing product: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateProduct request failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_productservice_product_create]

module.exports = { createProduct };