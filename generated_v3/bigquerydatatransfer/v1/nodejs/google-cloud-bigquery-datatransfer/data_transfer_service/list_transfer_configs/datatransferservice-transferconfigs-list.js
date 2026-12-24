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

// [START bigquerydatatransfer_v1_datatransferservice_transferconfigs_list]

const {DataTransferServiceClient} = require('@google-cloud/bigquery-data-transfer');
const {status} = require('@grpc/grpc-js');

/**
 * Lists BigQuery Data Transfer Service configurations in a given location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location of the transfer configurations.
 * @returns {Promise<Array<object>>} The list of transfer configurations.
 */
async function listTransferConfigs(projectId, locationId) {
  const client = new DataTransferServiceClient();

  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [transferConfigs] = await client.listTransferConfigs({parent});

    for (const config of transferConfigs) {
      console.log(`Transfer config: ${config.name}`);
      console.log(`  Display name: ${config.displayName}`);
      console.log(`  Data source ID: ${config.dataSourceId}`);
    }

    return transferConfigs;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListTransferConfigs request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END bigquerydatatransfer_v1_datatransferservice_transferconfigs_list]

module.exports = { listTransferConfigs };