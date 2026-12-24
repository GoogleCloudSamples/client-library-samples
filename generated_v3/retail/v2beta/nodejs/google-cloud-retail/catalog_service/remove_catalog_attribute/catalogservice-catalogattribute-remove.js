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

// [START retail_v2beta_catalogservice_remove_catalog_attribute]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the removeCatalogAttribute method
 *
 * @param {string} locationId - The Google Cloud location for the catalog, typically 'global'.
 * @param {string} catalogId - The ID of the catalog, typically 'default_catalog'.
 * @param {string} key - The key of the catalog attribute to remove, such as a custom attribute or a system attribute.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function removeCatalogAttribute(locationId, catalogId, key, projectId) {
  try {
    const attributesConfig = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/attributesConfig`;

    const request = {
      attributesConfig,
      key,
    };

    // Remove the attribute configuration from the catalog
    const [response] = await client.removeCatalogAttribute(request);
    console.log(`Removed catalog attribute: ${key}`);
    console.log(`Updated attributes configuration: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: RemoveCatalogAttribute request failed for key ${key} in catalog ${catalogId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_catalogservice_remove_catalog_attribute]

module.exports = { removeCatalogAttribute };