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

// [START networkconnectivity_v1_datatransferservice_multiclouddatatransferconfigs_list]

const {DataTransferServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new DataTransferServiceClient();

/**
 * Use the listMulticloudDataTransferConfigs method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or a supported region), or '-' for all locations.
 */
async function listMulticloudDataTransferConfigs(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const [configs] = await client.listMulticloudDataTransferConfigs({
      parent,
    });

    for (const config of configs) {
      console.log(`Multicloud Data Transfer Config: ${config.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the parent resource exists and the identifiers are correct: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Error: Verify that the account has sufficient access permissions: ${err.message}`);
    } else {
      console.error(`Error: ListMulticloudDataTransferConfigs request failed for location ${locationId} in project ${projectId}: ${err.message}`);
    }
  }
}

// [END networkconnectivity_v1_datatransferservice_multiclouddatatransferconfigs_list]

module.exports = { listMulticloudDataTransferConfigs };