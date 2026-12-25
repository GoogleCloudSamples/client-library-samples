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

// [START livestream_v1_livestreamservice_asset_get]
'use strict';

const {LivestreamServiceClient} = require('@google-cloud/livestream');
const {status} = require('@grpc/grpc-js');

const client = new LivestreamServiceClient();

/**
 * Retrieves a Livestream asset.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Livestream asset is located (for example, 'us-central1').
 * @param {string} assetId - The identifier of the Livestream asset (for example, 'example-asset-id').
 */
async function getAsset(projectId, locationId, assetId) {
  const name = `projects/${projectId}/locations/${locationId}/assets/${assetId}`;

  try {
    const [asset] = await client.getAsset({
      name,
    });

    console.log(`Asset name: ${asset.name}`);
    if (asset.createTime) {
      console.log(`Create time: ${asset.createTime.seconds}`);
    }
    console.log(`State: ${asset.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Asset not found (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while accessing asset (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else {
      console.error(`error: API error retrieving asset (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getAsset };
// [END livestream_v1_livestreamservice_asset_get]