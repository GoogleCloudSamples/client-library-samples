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

// [START retail_v2_servingconfigservice_servingconfigs_list]

const {ServingConfigServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ServingConfigServiceClient();

/**
 * Use the listServingConfigs method
 *
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} catalogId - The ID of the catalog (for example, 'default_catalog').
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listServingConfigs(locationId, catalogId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;

    const request = {
      parent,
    };

    const [servingConfigs] = await client.listServingConfigs(request);

    for (const servingConfig of servingConfigs) {
      console.log(`Serving config name: ${servingConfig.name}`);
      console.log(`Display name: ${servingConfig.displayName}`);
      console.log(`Solution type: ${servingConfig.solutionType}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the catalog exists and the resource identifiers are correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListServingConfigs request failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END retail_v2_servingconfigservice_servingconfigs_list]

module.exports = { listServingConfigs };