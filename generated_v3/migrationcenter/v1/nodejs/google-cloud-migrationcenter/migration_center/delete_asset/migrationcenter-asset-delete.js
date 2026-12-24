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

// [START migrationcenter_v1_migrationcenter_asset_delete]
'use strict';

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');
const {status} = require('@grpc/grpc-js');

const client = new MigrationCenterClient();

/**
 * Use the deleteAsset method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) where the asset is hosted.
 * @param {string} assetId - The server-generated ID of the asset to delete.
 */
async function deleteAsset(projectId, locationId, assetId) {
  const name = `projects/${projectId}/locations/${locationId}/assets/${assetId}`;

  try {
    const request = {
      name,
    };

    await client.deleteAsset(request);
    console.log(`Deleted asset: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Asset not found (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied when attempting to delete asset (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${name}`);
    } else {
      console.error(`error: API error deleting asset (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteAsset };
// [END migrationcenter_v1_migrationcenter_asset_delete]