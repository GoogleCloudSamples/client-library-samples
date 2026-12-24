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

// [START dataplex_v1_datascanservice_datascan_update]
'use strict';

const {DataScanServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataScanServiceClient();

/**
 * Updates a DataScan resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the DataScan resides (for example, us-central1).
 * @param {string} dataScanId - The identifier of the DataScan to update.
 */
async function updateDataScan(projectId, locationId, dataScanId) {
  try {
    const dataScan = {
      name: `projects/${projectId}/locations/${locationId}/dataScans/${dataScanId}`,
      description: 'Updated DataScan description',
      dataProfileSpec: {},
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateDataScan({
      dataScan,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated DataScan: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: DataScan resource not found (projectId=${projectId}, locationId=${locationId}, dataScanId=${dataScanId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, dataScanId=${dataScanId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, dataScanId=${dataScanId}): ${err.message}`);
    } else {
      console.error(`error: API operation failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}, dataScanId=${dataScanId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateDataScan };
// [END dataplex_v1_datascanservice_datascan_update]