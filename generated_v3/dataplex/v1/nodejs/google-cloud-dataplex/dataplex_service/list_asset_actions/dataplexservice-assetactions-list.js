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

// [START dataplex_v1_dataplexservice_assetactions_list]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataplexServiceClient();

/**
 * Lists actions on a Dataplex asset.
 *
 * @param {string} locationId - The Google Cloud region where the Dataplex lake is located (for example, 'us-central1').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} lakeId - The identifier of the Dataplex Lake (for example, 'example-lake').
 * @param {string} zoneId - The identifier of the Dataplex Zone (for example, 'example-zone').
 * @param {string} assetId - The identifier of the Dataplex Asset (for example, 'example-asset').
 */
async function listAssetActions(locationId, projectId, lakeId, zoneId, assetId) {
  const parent = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/zones/${zoneId}/assets/${assetId}`;

  try {
    const [actions] = await client.listAssetActions({
      parent,
    });

    if (actions.length === 0) {
      console.log(`No actions found for asset: ${assetId}`);
      return;
    }

    console.log(`Actions for asset ${assetId}:`);
    for (const action of actions) {
      console.log(`- Name: ${action.name}`);
      console.log(`  Category: ${action.category}`);
      console.log(`  Issue: ${action.issue}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Asset not found: ${parent}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing ${parent}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument specified for ${parent}: ${err.message}`);
    } else {
      console.error(`API error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listAssetActions };
// [END dataplex_v1_dataplexservice_assetactions_list]