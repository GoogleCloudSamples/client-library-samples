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

// [START retail_v2beta_productservice_purge_products]

const {ProductServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ProductServiceClient();

/**
 * Use the purgeProducts method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} catalogId - The ID of the Retail catalog.
 * @param {string} locationId - The Google Cloud location or region for the Retail catalog.
 * @param {string} branchId - The ID of the catalog branch.
 */
async function purgeProducts(projectId, catalogId, locationId, branchId) {
  try {
    const filter = '*';
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/branches/${branchId}`;
    const force = true;

    const [operation] = await client.purgeProducts({
      parent,
      filter,
      force,
    });

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Purged products count: ${response.purgeCount}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog branch exists and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: PurgeProducts request failed for branch ${branchId} in catalog ${catalogId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_productservice_purge_products]

module.exports = { purgeProducts };