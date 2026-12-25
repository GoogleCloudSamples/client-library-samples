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

// [START retail_v2alpha_catalogservice_defaultbranch_get]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the getDefaultBranch method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location for the catalog. For Retail catalogs, this is typically 'global'.
 * @param {string} catalogId - The catalog ID. The default catalog is 'default_catalog'.
 */
async function getDefaultBranch(projectId, locationId, catalogId) {
  try {
    // Construct the fully-qualified catalog resource name.
    const catalog = client.catalogPath(projectId, locationId, catalogId);
    const request = {
      catalog,
    };

    const [response] = await client.getDefaultBranch(request);
    console.log(`Retrieved default branch: ${response.branch}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetDefaultBranch request failed for catalog ${catalogId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_catalogservice_defaultbranch_get]

module.exports = { getDefaultBranch };