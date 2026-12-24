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

// [START retail_v2beta_servingconfigservice_servingconfig_create]

const {ServingConfigServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ServingConfigServiceClient();

/**
 * Use the createServingConfig method
 *
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} catalogId - The ID of the Retail Catalog, typically 'default_catalog'.
 * @param {string} servingConfigId - The caller-chosen ID for the serving config to create. Must be 4 to 63 characters long and match /[a-z][0-9]-_/.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function createServingConfig(locationId, catalogId, servingConfigId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;
    const servingConfig = {
      displayName: 'Sample Serving Config',
      solutionTypes: ['SOLUTION_TYPE_SEARCH'],
    };

    const request = {
      parent,
      servingConfig,
      servingConfigId,
    };

    const [response] = await client.createServingConfig(request);
    console.log(`Created serving config: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the ID is unique or provide a different ID: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateServingConfig failed for serving config ${servingConfigId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_servingconfigservice_servingconfig_create]

module.exports = { createServingConfig };