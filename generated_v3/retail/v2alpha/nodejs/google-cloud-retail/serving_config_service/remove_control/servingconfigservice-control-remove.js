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

// [START retail_v2alpha_servingconfigservice_remove_control]

const {ServingConfigServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ServingConfigServiceClient();

/**
 * Use the removeControl method
 *
 * @param {string} locationId - The Google Cloud location ID (for Retail ServingConfigs, typically 'global').
 * @param {string} catalogId - The Retail Catalog ID, typically 'default_catalog'.
 * @param {string} servingConfigId - The ID of the ServingConfig from which the control is removed.
 * @param {string} controlId - The ID of the Control to remove from the ServingConfig.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function removeControl(locationId, catalogId, servingConfigId, controlId, projectId) {
  try {
    const servingConfig = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/servingConfigs/${servingConfigId}`;

    const request = {
      servingConfig,
      controlId,
    };

    const [response] = await client.removeControl(request);
    console.log(`Removed control ${controlId} from serving config: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the serving config and control exist and the IDs are correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the control is currently linked to the serving config: ${err.message}`
      );
    } else {
      console.error(
        `Error: RemoveControl request failed for serving config ${servingConfigId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_servingconfigservice_remove_control]

module.exports = { removeControl };