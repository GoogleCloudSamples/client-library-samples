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

// [START migrationcenter_v1_migrationcenter_asset_update]
'use strict';

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');
const {status} = require('@grpc/grpc-js');

const client = new MigrationCenterClient();

/**
 * Updates the labels of an existing Migration Center asset.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region/location ID where the asset resides (for example, 'us-central1').
 * @param {string} assetId - The server-generated ID of the asset to update.
 */
async function updateAsset(projectId, locationId, assetId) {
  try {
    const asset = {
      name: `projects/${projectId}/locations/${locationId}/assets/${assetId}`,
      labels: {
        env: 'test',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    const request = {
      asset,
      updateMask,
    };

    const [response] = await client.updateAsset(request);
    console.log(`Updated asset: ${response.name}`);
    console.log(`Labels: ${JSON.stringify(response.labels)}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Asset not found (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update asset (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateAsset };
// [END migrationcenter_v1_migrationcenter_asset_update]