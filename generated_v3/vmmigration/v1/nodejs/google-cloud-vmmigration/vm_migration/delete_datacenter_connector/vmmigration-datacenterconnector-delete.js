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

// [START vmmigration_v1_vmmigration_datacenterconnector_delete]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Use the deleteDatacenterConnector method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) ID.
 * @param {string} sourceId - The migration source ID.
 * @param {string} datacenterConnectorId - The datacenter connector ID.
 */
async function deleteDatacenterConnector(projectId, locationId, sourceId, datacenterConnectorId) {
  try {
    const name = client.datacenterConnectorPath(
      projectId,
      locationId,
      sourceId,
      datacenterConnectorId
    );

    const [operation] = await client.deleteDatacenterConnector({name});
    await operation.promise();

    console.log(`Deleted datacenter connector: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: DeleteDatacenterConnector request failed for datacenter connector ${datacenterConnectorId} in source ${sourceId}, location ${locationId}, project ${projectId}: ${err.message}`
    );
  }
}

// [END vmmigration_v1_vmmigration_datacenterconnector_delete]

module.exports = { deleteDatacenterConnector };