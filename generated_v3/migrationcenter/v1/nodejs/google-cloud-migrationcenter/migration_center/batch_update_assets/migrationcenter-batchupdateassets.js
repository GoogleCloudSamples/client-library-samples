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

// [START migrationcenter_v1_migrationcenter_assets_batchupdate]
'use strict';

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');
const {status} = require('@grpc/grpc-js');

const client = new MigrationCenterClient();

/**
 * Use the batchUpdateAssets method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) where the assets reside, such as `us-central1`.
 * @param {string} assetId - The server-generated ID of the Migration Center asset to update. Retrieve this ID from an existing asset (for example, via ListAssets).
 */
async function batchUpdateAssets(projectId, locationId, assetId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const requests = [
      {
        asset: {
          name: `${parent}/assets/${assetId}`,
          labels: {
            env: 'production',
          },
        },
        updateMask: {
          paths: ['labels'],
        },
      },
    ];

    const [response] = await client.batchUpdateAssets({
      parent,
      requests,
    });

    console.log(`Updated ${response.assets ? response.assets.length : 0} asset(s).`);
    if (response.assets) {
      for (const asset of response.assets) {
        console.log(`Asset name: ${asset.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    } else {
      console.error(`error: batchUpdateAssets failed (projectId=${projectId}, locationId=${locationId}, assetId=${assetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { batchUpdateAssets };
// [END migrationcenter_v1_migrationcenter_assets_batchupdate]