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

// [START retail_v2beta_catalogservice_add_catalog_attribute]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the addCatalogAttribute method
 *
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} catalogId - The ID of the catalog (for example, 'default_catalog').
 */
async function addCatalogAttribute(locationId, projectId, catalogId) {
  try {
    const catalogAttribute = {
      key: 'attributes.custom_attribute',
      indexableOption: 'INDEXABLE_ENABLED',
      dynamicFacetableOption: 'DYNAMIC_FACETABLE_ENABLED',
      searchableOption: 'SEARCHABLE_ENABLED',
    };
    const attributesConfig = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/attributesConfig`;

    const request = {
      attributesConfig,
      catalogAttribute,
    };

    const [response] = await client.addCatalogAttribute(request);
    console.log(`Added catalog attribute: ${catalogAttribute.key}`);
    console.log(`Updated attributes config: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the attributes config resource exists and the catalog ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the attribute key is unique or update the existing attribute: ${err.message}`
      );
    } else {
      console.error(
        `Error: addCatalogAttribute request failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_catalogservice_add_catalog_attribute]

module.exports = { addCatalogAttribute };