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

// [START retail_v2alpha_catalogservice_remove_catalog_attribute]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the removeCatalogAttribute method
 *
 * @param {string} locationId - The Google Cloud location (region or 'global'). Retail API commonly uses 'global'.
 * @param {string} catalogId - The catalog ID, such as 'default_catalog'.
 * @param {string} key - The attribute name key of the catalog attribute to remove (for example, 'attributes.custom_attribute').
 * @param {string} projectId - The Google Cloud project ID.
 */
async function removeCatalogAttribute(locationId, catalogId, key, projectId) {
  try {
    const attributesConfig = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/attributesConfig`;

    const request = {
      attributesConfig,
      key,
    };

    const [response] = await client.removeCatalogAttribute(request);
    console.log(`Removed catalog attribute: ${key}`);
    console.log(`Attributes config resource name: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog and attribute key exist and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: RemoveCatalogAttribute request failed for key ${key} in catalog ${catalogId} for project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_catalogservice_remove_catalog_attribute]

module.exports = { removeCatalogAttribute };