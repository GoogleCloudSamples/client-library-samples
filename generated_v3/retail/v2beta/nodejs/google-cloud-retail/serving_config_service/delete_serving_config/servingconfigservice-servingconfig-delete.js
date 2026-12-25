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

// [START retail_v2beta_servingconfigservice_servingconfig_delete]

const {ServingConfigServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new ServingConfigServiceClient();

/**
 * Use the deleteServingConfig method
 *
 * @param {string} locationId - The Google Cloud location for the catalog. Use 'global' for the Retail API.
 * @param {string} catalogId - The ID of the catalog containing the serving config.
 * @param {string} servingConfigId - The ID of the serving config to delete. Must be 4 to 63 characters matching regex /[a-z][0-9]-_/.
 * @param {string} projectNumber - The Google Cloud project number.
 */
async function deleteServingConfig(locationId, catalogId, servingConfigId, projectNumber) {
  try {
    const name = `projects/${projectNumber}/locations/${locationId}/catalogs/${catalogId}/servingConfigs/${servingConfigId}`;

    const request = {
      name,
    };

    await client.deleteServingConfig(request);
    console.log(`Deleted serving config: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the serving config exists and that the ID is valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteServingConfig failed for serving config ${servingConfigId} in catalog ${catalogId}, location ${locationId}, project ${projectNumber}: ${err.message}`
      );
    }
  }
}

// [END retail_v2beta_servingconfigservice_servingconfig_delete]

module.exports = { deleteServingConfig };