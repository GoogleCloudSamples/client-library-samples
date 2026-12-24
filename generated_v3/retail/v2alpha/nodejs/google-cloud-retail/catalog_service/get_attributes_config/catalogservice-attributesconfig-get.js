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

// [START retail_v2alpha_catalogservice_attributesconfig_get]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the getAttributesConfig method
 *
 * @param {string} locationId - The Google Cloud location ID. For the Retail API, typically 'global'.
 * @param {string} catalogId - The Retail catalog ID, typically 'default_catalog'.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getAttributesConfig(locationId, catalogId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/attributesConfig`;

    const request = {
      name,
    };

    const [response] = await client.getAttributesConfig(request);
    console.log(`Attributes config name: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the catalog and attributes configuration exist and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetAttributesConfig failed for catalog ${catalogId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_catalogservice_attributesconfig_get]

module.exports = { getAttributesConfig };