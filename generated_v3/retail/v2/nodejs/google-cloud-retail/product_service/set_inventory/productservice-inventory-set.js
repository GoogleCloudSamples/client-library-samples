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

// [START retail_v2_productservice_set_inventory]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Updates inventory information for an existing product.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location of the catalog. Typically 'global'.
 * @param {string} catalogId - The catalog ID, typically 'default_catalog'.
 * @param {string} branchId - The branch ID, typically '0' or 'default_branch'.
 * @param {string} productId - The ID of the product for which to update inventory.
 */
async function setInventory(projectId, locationId, catalogId, branchId, productId) {
  try {
    const productName = client.productPath(
      projectId,
      locationId,
      catalogId,
      branchId,
      productId
    );

    const inventory = {
      name: productName,
      availability: 'IN_STOCK',
    };

    const setMask = {
      paths: ['availability'],
    };

    const request = {
      inventory,
      setMask,
    };

    const [operation] = await client.setInventory(request);
    await operation.promise();

    console.log(`Updated inventory for product: ${productName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the product exists and the product ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: SetInventory request failed for product ${productId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_productservice_set_inventory]

module.exports = { setInventory };