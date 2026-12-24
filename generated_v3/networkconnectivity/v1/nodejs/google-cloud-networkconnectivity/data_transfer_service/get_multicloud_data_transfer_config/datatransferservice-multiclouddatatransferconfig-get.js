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

// [START networkconnectivity_v1_datatransferservice_multiclouddatatransferconfig_get]

const {DataTransferServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new DataTransferServiceClient();

/**
 * Use the getMulticloudDataTransferConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} multicloudDataTransferConfigId - The ID of the multicloud data transfer config. This identifier is caller-specified upon creation.
 */
async function getMulticloudDataTransferConfig(projectId, locationId, multicloudDataTransferConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/multicloudDataTransferConfigs/${multicloudDataTransferConfigId}`;
    const [response] = await client.getMulticloudDataTransferConfig({name});

    console.log(`Retrieved multicloud data transfer config: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetMulticloudDataTransferConfig request failed for config ${multicloudDataTransferConfigId} at location ${locationId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END networkconnectivity_v1_datatransferservice_multiclouddatatransferconfig_get]

module.exports = { getMulticloudDataTransferConfig };