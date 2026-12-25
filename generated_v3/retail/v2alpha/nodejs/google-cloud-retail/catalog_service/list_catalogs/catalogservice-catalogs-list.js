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

// [START retail_v2alpha_catalogservice_catalogs_list]

const {CatalogServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Lists the catalogs associated with a location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (typically 'global').
 */
async function listCatalogs(projectId, locationId) {
  const parent = `projects/${projectId}/locations/${locationId}`;

  const request = {
    parent,
  };

  try {
    const [catalogs] = await client.listCatalogs(request);
    for (const catalog of catalogs) {
      console.log(`Catalog: ${catalog.name}`);
      console.log(`Display name: ${catalog.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and that the project ID and location ID are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListCatalogs request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_catalogservice_catalogs_list]

module.exports = { listCatalogs };