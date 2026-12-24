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

// [START retail_v2_catalogservice_add_catalog_attribute]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the addCatalogAttribute method
 *
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} catalogId - The ID of the Retail catalog (for example, 'default_catalog').
 * @param {string} projectId - The Google Cloud project ID.
 */
async function addCatalogAttribute(locationId, catalogId, projectId) {
  try {
    const attributesConfig = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/attributesConfig`;
    const catalogAttribute = {
      key: 'attributes.example_attribute',
      indexableOption: 'INDEXABLE_ENABLED',
      dynamicFacetableOption: 'DYNAMIC_FACETABLE_ENABLED',
      searchableOption: 'SEARCHABLE_ENABLED',
    };

    const request = {
      attributesConfig,
      catalogAttribute,
    };

    const [response] = await client.addCatalogAttribute(request);
    console.log(`Added catalog attribute to: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog resource exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Provide a unique attribute key or update the existing catalog attribute: ${err.message}`
      );
    } else {
      console.error(
        `Error: AddCatalogAttribute request failed for catalog ${catalogId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2_catalogservice_add_catalog_attribute]

module.exports = { addCatalogAttribute };