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

// [START dataplex_v1_dataplexservice_lake_update]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataplexServiceClient();

/**
 * Updates an existing Dataplex lake.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the Dataplex lake (for example, 'us-central1').
 * @param {string} lakeId - The identifier of the Dataplex lake.
 */
async function updateLake(projectId, locationId, lakeId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const lake = {
      name: `projects/${projectId}/locations/${locationId}/lakes/${lakeId}`,
      description: 'Updated description for Dataplex lake',
    };

    const request = {
      lake,
      updateMask,
    };

    const [operation] = await client.updateLake(request);
    const [response] = await operation.promise();

    console.log(`Updated lake: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Lake not found: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`API error (${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateLake };
// [END dataplex_v1_dataplexservice_lake_update]