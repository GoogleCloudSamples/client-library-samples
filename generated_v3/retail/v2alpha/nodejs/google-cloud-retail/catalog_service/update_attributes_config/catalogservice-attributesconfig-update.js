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

// [START retail_v2alpha_catalogservice_attributesconfig_update]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the updateAttributesConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Retail API location ID, such as 'global'.
 * @param {string} catalogId - The Retail catalog ID, such as 'default_catalog'.
 */
async function updateAttributesConfig(projectId, locationId, catalogId) {
  try {
    const sampleAttribute = {
      key: 'attributes.sample_attribute',
      indexableOption: 'INDEXABLE_ENABLED',
      dynamicFacetableOption: 'DYNAMIC_FACETABLE_ENABLED',
      searchableOption: 'SEARCHABLE_ENABLED',
    };

    const attributesConfig = {
      name: `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/attributesConfig`,
      catalogAttributes: {
        'attributes.sample_attribute': sampleAttribute,
      },
    };

    const updateMask = {
      paths: ['catalog_attributes'],
    };

    const [response] = await client.updateAttributesConfig({
      attributesConfig,
      updateMask,
    });

    console.log(`Updated attributes config: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog resource exists and the identifiers are correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: UpdateAttributesConfig request failed for catalog ${catalogId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END retail_v2alpha_catalogservice_attributesconfig_update]

module.exports = { updateAttributesConfig };