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

// [START retail_v2alpha_catalogservice_batch_remove_catalog_attributes]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the batchRemoveCatalogAttributes method
 *
 * @param {string} locationId - The Google Cloud location where the catalog is hosted (typically 'global').
 * @param {string} catalogId - The ID of the catalog, such as 'default_catalog'.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function batchRemoveCatalogAttributes(locationId, catalogId, projectId) {
  try {
    const attributesConfig = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/attributesConfig`;
    const attributeKeys = ['product_feature'];

    const request = {
      attributesConfig,
      attributeKeys,
    };

    const [response] = await client.batchRemoveCatalogAttributes(request);
    console.log(`Updated attributes configuration: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the attributes configuration exists and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchRemoveCatalogAttributes request failed for catalog ${catalogId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_catalogservice_batch_remove_catalog_attributes]

module.exports = { batchRemoveCatalogAttributes };