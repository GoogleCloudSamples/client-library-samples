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

// [START cloudbilling_v1_cloudcatalog_skus_list]

const {CloudCatalogClient} = require('@google-cloud/billing');
const {status} = require('@grpc/grpc-js');

const client = new CloudCatalogClient();

/**
 * Lists SKUs for a specified Google Cloud service.
 *
 * @param {string} serviceId - The service identifier to list SKUs for, obtained from listing services.
 */
async function listSkus(serviceId) {
  try {
    // Format the resource name as services/<service_id>
    const parent = `services/${serviceId}`;

    const [skus] = await client.listSkus({parent});

    for (const sku of skus) {
      console.log(`SKU ID: ${sku.skuId}, Description: ${sku.description}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListSkus request failed for service ${serviceId}: ${err.message}`
    );
  }
}

// [END cloudbilling_v1_cloudcatalog_skus_list]

module.exports = { listSkus };