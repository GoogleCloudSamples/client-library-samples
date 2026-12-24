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

// [START retail_v2alpha_productservice_products_list]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the listProducts method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, typically 'global'.
 */
async function listProducts(projectId, locationId) {
  const parent = `projects/${projectId}/locations/${locationId}/catalogs/default_catalog/branches/0`;

  try {
    const request = {
      parent,
    };

    const [products] = await client.listProducts(request);
    for (const product of products) {
      console.log(`Product: ${product.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListProducts request failed for branch 0 in catalog default_catalog for project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_productservice_products_list]

module.exports = { listProducts };