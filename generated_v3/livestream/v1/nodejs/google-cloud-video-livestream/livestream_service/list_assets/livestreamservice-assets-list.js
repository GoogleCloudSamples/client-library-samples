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

// [START livestream_v1_livestreamservice_assets_list]

const {LivestreamServiceClient} = require('@google-cloud/livestream');
const {status} = require('@grpc/grpc-js');

const client = new LivestreamServiceClient();

/**
 * Lists assets in a specified location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 */
async function listAssets(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [assets] = await client.listAssets({
      parent,
    });

    console.log(`Assets in ${locationId}:`);
    for (const asset of assets) {
      console.log(`- ${asset.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the location exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListAssets request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END livestream_v1_livestreamservice_assets_list]

module.exports = { listAssets };