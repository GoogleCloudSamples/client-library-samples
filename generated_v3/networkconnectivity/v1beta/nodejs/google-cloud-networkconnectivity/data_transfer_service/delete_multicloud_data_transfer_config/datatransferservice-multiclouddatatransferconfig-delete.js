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

// [START networkconnectivity_v1beta_datatransferservice_multiclouddatatransferconfig_delete]

const {DataTransferServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new DataTransferServiceClient();

/**
 * Use the deleteMulticloudDataTransferConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region.
 * @param {string} multicloudDataTransferConfigId - The caller-specified ID of the MulticloudDataTransferConfig to delete.
 */
async function deleteMulticloudDataTransferConfig(projectId, locationId, multicloudDataTransferConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/multicloudDataTransferConfigs/${multicloudDataTransferConfigId}`;

    // Initiates deletion of the multicloud data transfer configuration
    const [operation] = await client.deleteMulticloudDataTransferConfig({
      name,
    });

    // Wait for the long-running operation to complete
    await operation.promise();

    console.log(`Deleted multicloud data transfer config: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteMulticloudDataTransferConfig request failed for multicloud data transfer config ${multicloudDataTransferConfigId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkconnectivity_v1beta_datatransferservice_multiclouddatatransferconfig_delete]

module.exports = { deleteMulticloudDataTransferConfig };