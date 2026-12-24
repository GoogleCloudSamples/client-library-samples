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

// [START retail_v2beta_productservice_set_inventory]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the setInventory method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, typically 'global'.
 * @param {string} catalogId - The catalog ID, such as 'default_catalog'.
 * @param {string} branchId - The branch ID, such as 'default_branch' or '0'.
 * @param {string} productId - The ID of the product whose inventory is being set.
 */
async function setInventory(projectId, locationId, catalogId, branchId, productId) {
  try {
    const productName = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/branches/${branchId}/products/${productId}`;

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

    console.log(`Inventory set successfully for product: ${productId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: SetInventory request failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_productservice_set_inventory]

module.exports = { setInventory };