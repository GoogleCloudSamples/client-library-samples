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

// [START dataplex_v1_datascanservice_datascan_delete]
'use strict';

const {DataScanServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataScanServiceClient();

/**
 * Deletes a Dataplex data scan.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} dataScanId - Identifier of the DataScan to delete (for example, 'example-datascan').
 */
async function deleteDataScan(projectId, locationId, dataScanId) {
  try {
    const name = client.dataScanPath(projectId, locationId, dataScanId);

    // DeleteDataScan is a long-running operation; await completion before proceeding.
    const [operation] = await client.deleteDataScan({name});
    await operation.promise();

    console.log(`Deleted data scan: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: data scan not found (project_id=${projectId}, location=${locationId}, data_scan_id=${dataScanId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to delete data scan (project_id=${projectId}, location=${locationId}, data_scan_id=${dataScanId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = {deleteDataScan};
// [END dataplex_v1_datascanservice_datascan_delete]