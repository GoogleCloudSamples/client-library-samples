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

// [START migrationcenter_v1_migrationcenter_asset_get]
'use strict';

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');
const {status} = require('@grpc/grpc-js');

const client = new MigrationCenterClient();

/**
 * Retrieves details for a Migration Center asset.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for Migration Center (for example, us-central1).
 * @param {string} assetId - The server-generated ID of the asset. Retrieve an existing ID from a ListAssets response or an import/discovery report.
 */
async function getAsset(projectId, locationId, assetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/assets/${assetId}`;
    const request = {
      name,
    };

    const [asset] = await client.getAsset(request);

    console.log(`Asset name: ${asset.name}`);
    if (asset.createTime && asset.createTime.seconds) {
      console.log(`Create time: ${new Date(Number(asset.createTime.seconds) * 1000).toISOString()}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Asset not found (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied when retrieving asset (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API error (code ${err.code}, projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getAsset };
// [END migrationcenter_v1_migrationcenter_asset_get]