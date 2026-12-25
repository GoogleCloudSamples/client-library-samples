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

// [START licensemanager_v1_licensemanager_products_list]

const {LicenseManagerClient} = require('@google-cloud/licensemanager');
const {status} = require('@grpc/grpc-js');

const client = new LicenseManagerClient();

/**
 * Lists products in a specified location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID, such as 'us-central1'.
 */
async function listProducts(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [products] = await client.listProducts({parent});

    for (const product of products) {
      console.log(`Product: ${product.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the required access permissions are granted: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListProducts request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END licensemanager_v1_licensemanager_products_list]

module.exports = { listProducts };