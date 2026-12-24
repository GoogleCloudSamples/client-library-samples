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

// [START retail_v2alpha_catalogservice_set_default_branch]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Sets the default branch for a catalog.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location of the catalog.
 * @param {string} catalogId - The catalog ID. This is typically 'default_catalog'.
 * @param {string} branchId - The branch ID to set as the default branch ('0', '1', or '2').
 */
async function setDefaultBranch(projectId, locationId, catalogId, branchId) {
  try {
    // Construct the resource name for the catalog.
    const catalog = client.catalogPath(projectId, locationId, catalogId);

    const request = {
      catalog,
      branchId,
    };

    // Update the default branch used for search and query traffic.
    await client.setDefaultBranch(request);
    console.log(`Set default branch to: ${branchId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the branch ID is valid and active products are available: ${err.message}`
      );
    } else {
      console.error(
        `Error: SetDefaultBranch request failed for branch ${branchId} in catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_catalogservice_set_default_branch]

module.exports = { setDefaultBranch };