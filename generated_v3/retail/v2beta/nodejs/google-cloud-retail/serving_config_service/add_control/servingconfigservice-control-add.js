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

// [START retail_v2beta_servingconfigservice_add_control]

const {ServingConfigServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ServingConfigServiceClient();

/**
 * Use the addControl method
 *
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} catalogId - The catalog ID, such as 'default_catalog'.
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

    // Apply the control to the specified serving configuration
    const [response] = await client.addControl(request);
    console.log(`Added control ${controlId} to serving config: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the control is not already applied to the target resource: ${err.message}`
      );
    } else {
      console.error(
        `Error: AddControl request failed for serving config ${servingConfigId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_servingconfigservice_add_control]

module.exports = { addControl };