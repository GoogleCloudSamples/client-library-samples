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

// [START dataplex_v1_dataplexservice_asset_delete]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataplexServiceClient();

/**
 * Use the deleteAsset method
 *
 * @param {string} locationId - The Google Cloud region where the Dataplex resources are located (for example, 'us-central1').
 * @param {string} lakeId - The ID of the Dataplex lake containing the zone and asset.
 * @param {string} zoneId - The ID of the Dataplex zone containing the asset.
 * @param {string} assetId - The ID of the Dataplex asset to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteAsset(locationId, lakeId, zoneId, assetId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/zones/${zoneId}/assets/${assetId}`;

    // Initiates asset deletion and awaits the long-running operation
    const [operation] = await client.deleteAsset({name});
    const [response] = await operation.promise();

    console.log(`Asset deleted: ${name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Asset not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Asset deletion precondition failed: ${err.message}`);
    } else {
      console.error(`Failed to delete asset: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteAsset };
// [END dataplex_v1_dataplexservice_asset_delete]