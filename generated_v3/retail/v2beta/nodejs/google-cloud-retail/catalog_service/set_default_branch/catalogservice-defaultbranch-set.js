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

// [START retail_v2beta_catalogservice_set_default_branch]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Sets the default branch for a retail catalog.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location of the catalog, such as 'global'.
 * @param {string} catalogId - The catalog identifier, typically 'default_catalog'.
 * @param {string} branchId - The branch ID to set as default. Must be one of '0', '1', or '2'.
 */
async function setDefaultBranch(projectId, locationId, catalogId, branchId) {
  // Construct the resource name for the target catalog
  const catalog = client.catalogPath(projectId, locationId, catalogId);

  const request = {
    catalog,
    branchId,
  };

  try {
    await client.setDefaultBranch(request);
    console.log(`Default branch set to ${branchId} for catalog ${catalogId}.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Check that the branch is ready with active products before setting as default: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the branch ID is one of 0, 1, or 2: ${err.message}`
      );
    } else {
      console.error(
        `Error: SetDefaultBranch request failed for catalog ${catalogId} and branch ${branchId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_catalogservice_set_default_branch]

module.exports = {setDefaultBranch};