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

// [START retail_v2beta_productservice_product_create]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the createProduct method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} productId - The caller-chosen unique identifier for the product (e.g., 'sample_product_123'). Must be unique under the parent branch and at most 128 characters.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 */
async function createProduct(projectId, productId, locationId) {
  try {
    const product = {
      title: 'Sample Casual Shoes',
      categories: ['Apparel > Shoes'],
      languageCode: 'en-US',
    };
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/default_branch`;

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
        `Error: Verify that the identifier is unique and provide an unused ID: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: CreateProduct request failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END retail_v2beta_productservice_product_create]

module.exports = { createProduct };