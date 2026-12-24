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

// [START retail_v2alpha_servingconfigservice_servingconfig_delete]

const {ServingConfigServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ServingConfigServiceClient();

/**
 * Use the deleteServingConfig method
 *
 * @param {string} locationId - The Google Cloud location where the catalog is hosted, such as 'global'.
 * @param {string} catalogId - The ID of the catalog containing the serving config, such as 'default_catalog'.
 * @param {string} servingConfigId - The ID of the serving config to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteServingConfig(locationId, catalogId, servingConfigId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/servingConfigs/${servingConfigId}`;

    const request = {
      name,
    };

    await client.deleteServingConfig(request);
    console.log(`Deleted serving config: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the serving config exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteServingConfig request failed for serving config ${servingConfigId} in catalog ${catalogId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_servingconfigservice_servingconfig_delete]

module.exports = { deleteServingConfig };