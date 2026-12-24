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

// [START dataplex_v1_dataproductservice_dataassets_list]

const {DataProductServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataProductServiceClient();

/**
 * Use the listDataAssets method
 *
 * @param {string} locationId - The Google Cloud region where the data product is located.
 * @param {string} dataProductId - The identifier of the existing data product to list assets from.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listDataAssets(locationId, dataProductId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataProducts/${dataProductId}`;

    const [dataAssets] = await client.listDataAssets({
      parent,
    });

    for (const dataAsset of dataAssets) {
      console.log(`Data asset: ${dataAsset.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListDataAssets request failed for data product ${dataProductId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_dataproductservice_dataassets_list]

module.exports = { listDataAssets };