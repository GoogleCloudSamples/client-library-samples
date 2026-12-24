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

// [START retail_v2_servingconfigservice_add_control]

const {ServingConfigServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ServingConfigServiceClient();

/**
 * Adds a control to a serving config.
 *
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} catalogId - The ID of the catalog, typically 'default_catalog'.
 * @param {string} servingConfigId - The ID of the serving config.
 * @param {string} controlId - The ID of the control to apply.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function addControl(locationId, catalogId, servingConfigId, controlId, projectId) {
  try {
    const servingConfig = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/servingConfigs/${servingConfigId}`;

    const request = {
      servingConfig,
      controlId,
    };

    const [response] = await client.addControl(request);
    console.log(`Added control to serving config: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Verify that the serving config and control exist and the IDs are correct: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`Error: Verify that the control is not already added to the serving config: ${err.message}`);
    } else {
      console.error(`Error: AddControl request failed for serving config ${servingConfigId} and control ${controlId} in project ${projectId} and location ${locationId}: ${err.message}`);
    }
  }
}

// [END retail_v2_servingconfigservice_add_control]

module.exports = { addControl };