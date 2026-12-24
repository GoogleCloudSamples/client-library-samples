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

// [START retail_v2alpha_catalogservice_replace_catalog_attribute]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the replaceCatalogAttribute method
 *
 * @param {string} locationId - The Google Cloud location (region or 'global') where the Retail catalog is located.
 * @param {string} catalogId - The ID of the Retail catalog, typically 'default_catalog'.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function replaceCatalogAttribute(locationId, catalogId, projectId) {
  try {
    const attributesConfig = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/attributesConfig`;
    const catalogAttribute = {
      key: 'attributes.custom_attribute',
      retrievableOption: 'RETRIEVABLE_ENABLED',
    };
    const updateMask = {
      paths: ['retrievable_option'],
    };

    const request = {
      attributesConfig,
      catalogAttribute,
      updateMask,
    };

    const [response] = await client.replaceCatalogAttribute(request);
    console.log(`Replaced catalog attribute: ${response.key}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ReplaceCatalogAttribute request failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_catalogservice_replace_catalog_attribute]

module.exports = { replaceCatalogAttribute };