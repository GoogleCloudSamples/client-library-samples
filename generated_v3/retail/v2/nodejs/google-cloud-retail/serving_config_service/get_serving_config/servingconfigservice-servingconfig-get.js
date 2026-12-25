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

// [START retail_v2_servingconfigservice_servingconfig_get]

const {ServingConfigServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ServingConfigServiceClient();

/**
 * Use the getServingConfig method
 *
 * @param {string} locationId - The Google Cloud location for the catalog and serving config (must be 'global').
 * @param {string} catalogId - The ID of the catalog (for example, 'default_catalog').
 * @param {string} servingConfigId - The ID of the serving config (for example, 'default_search').
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getServingConfig(locationId, catalogId, servingConfigId, projectId) {
  try {
    // Construct the fully qualified resource name of the serving config
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/servingConfigs/${servingConfigId}`;

    const [servingConfig] = await client.getServingConfig({name});

    console.log(`Serving config: ${servingConfig.name}`);
    console.log(`Display name: ${servingConfig.displayName}`);
    console.log(`Model type: ${servingConfig.modelType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetServingConfig request failed for serving config ${servingConfigId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END retail_v2_servingconfigservice_servingconfig_get]

module.exports = { getServingConfig };