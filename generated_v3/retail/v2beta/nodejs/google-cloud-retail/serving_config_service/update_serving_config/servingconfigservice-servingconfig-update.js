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

// [START retail_v2beta_servingconfigservice_servingconfig_update]

const {ServingConfigServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ServingConfigServiceClient();

/**
 * Use the updateServingConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, typically 'global'.
 * @param {string} catalogId - The Retail catalog ID, typically 'default_catalog'.
 * @param {string} servingConfigId - The ID of the existing ServingConfig to update.
 */
async function updateServingConfig(projectId, locationId, catalogId, servingConfigId) {
  try {
    const servingConfig = {
      name: `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/servingConfigs/${servingConfigId}`,
      displayName: 'Updated Display Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      servingConfig,
      updateMask,
    };

    const [response] = await client.updateServingConfig(request);
    console.log(`Updated serving config: ${response.name}`);
    console.log(`Updated display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateServingConfig request failed for serving config ${servingConfigId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_servingconfigservice_servingconfig_update]

module.exports = { updateServingConfig };