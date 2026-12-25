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

// [START dataplex_v1_dataplexservice_lake_get]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataplexServiceClient();

/**
 * Use the getLake method
 *
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} lakeId - The user-defined identifier of the Lake.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getLake(locationId, lakeId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}`;
    const request = {
      name,
    };

    const [lake] = await client.getLake(request);

    console.log(`Lake name: ${lake.name}`);
    console.log(`Lake display name: ${lake.displayName}`);
    console.log(`Lake state: ${lake.state}`);

    return lake;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error('Lake resource was not found.');
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error('Caller lacks permission to access the lake.');
    } else {
      console.error(`Failed to retrieve lake: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getLake };
// [END dataplex_v1_dataplexservice_lake_get]