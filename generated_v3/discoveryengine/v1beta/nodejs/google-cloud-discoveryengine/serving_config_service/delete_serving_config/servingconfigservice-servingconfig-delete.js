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

// [START discoveryengine_v1beta_servingconfigservice_servingconfig_delete]
'use strict';

const {ServingConfigServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new ServingConfigServiceClient();

/**
 * Use the deleteServingConfig method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} dataStoreId - The unique identifier of the DataStore containing the ServingConfig.
 * @param {string} servingConfigId - The ID of the ServingConfig to delete (for example, 'example-serving-config-id').
 */
async function deleteServingConfig(projectId, locationId, dataStoreId, servingConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/servingConfigs/${servingConfigId}`;

    const request = {
      name,
    };

    await client.deleteServingConfig(request);
    console.log(`Deleted serving config: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: serving config ${servingConfigId} not found in project ${projectId}, location ${locationId}, dataStore ${dataStoreId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: serving config ${servingConfigId} cannot be deleted in project ${projectId}, location ${locationId}, dataStore ${dataStoreId}: ${err.message}`);
    } else {
      console.error(`error: failed to delete serving config ${servingConfigId} in project ${projectId}, location ${locationId}, dataStore ${dataStoreId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteServingConfig };
// [END discoveryengine_v1beta_servingconfigservice_servingconfig_delete]