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

// [START retail_v2alpha_catalogservice_catalog_update]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the updateCatalog method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location of the catalog, typically 'global'.
 * @param {string} catalogId - The ID of the Retail catalog, typically 'default_catalog'.
 */
async function updateCatalog(projectId, locationId, catalogId) {
  try {
    const catalog = {
      name: `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`,
      productLevelConfig: {
        ingestionProductType: 'primary',
        merchantCenterProductIdField: 'offerId',
      },
    };
    const updateMask = {
      paths: ['product_level_config'],
    };

    const request = {
      catalog,
      updateMask,
    };

    const [response] = await client.updateCatalog(request);
    console.log(`Updated catalog: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateCatalog request failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_catalogservice_catalog_update]

module.exports = { updateCatalog };