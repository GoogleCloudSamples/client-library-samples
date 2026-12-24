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

// [START dataplex_v1_dataplexservice_asset_update]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');

const client = new DataplexServiceClient();

/**
 * Updates the description of an existing Dataplex asset.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the lake is located.
 * @param {string} lakeId - The identifier of the Dataplex lake containing the asset.
 * @param {string} zoneId - The identifier of the Dataplex zone containing the asset.
 * @param {string} assetId - The identifier of the Dataplex asset to update.
 */
async function updateAsset(projectId, locationId, lakeId, zoneId, assetId) {
  try {
    const asset = {
      name: `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/zones/${zoneId}/assets/${assetId}`,
      description: 'Updated asset description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateAsset({
      asset,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated asset: ${response.name}`);
    if (response.description) {
      console.log(`Description: ${response.description}`);
    }
  } catch (err) {
    console.error(
      `error: failed to update asset ${assetId} in project=${projectId}, location=${locationId}, lake=${lakeId}, zone=${zoneId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateAsset };
// [END dataplex_v1_dataplexservice_asset_update]