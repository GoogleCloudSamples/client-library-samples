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

// [START dataplex_v1_datascanservice_run_data_scan]

const {DataScanServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataScanServiceClient();

/**
 * Use the runDataScan method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the DataScan is located.
 * @param {string} dataScanId - The ID of the DataScan.
 */
async function runDataScan(projectId, locationId, dataScanId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataScans/${dataScanId}`;

    const [response] = await client.runDataScan({name});

    console.log(`Triggered DataScan job: ${response.job.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: RunDataScan request failed for data scan ${dataScanId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_datascanservice_run_data_scan]

module.exports = { runDataScan };