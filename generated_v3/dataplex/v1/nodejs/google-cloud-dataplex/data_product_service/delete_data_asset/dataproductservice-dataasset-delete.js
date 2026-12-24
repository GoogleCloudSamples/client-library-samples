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

// [START dataplex_v1_dataproductservice_dataasset_delete]

const {DataProductServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataProductServiceClient();

/**
 * Use the deleteDataAsset method
 *
 * @param {string} locationId - The Google Cloud region where the data asset is located.
 * @param {string} dataProductId - The identifier of the parent DataProduct containing the DataAsset.
 * @param {string} dataAssetId - The identifier of the existing DataAsset to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteDataAsset(locationId, dataProductId, dataAssetId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataProducts/${dataProductId}/dataAssets/${dataAssetId}`;

    const [operation] = await client.deleteDataAsset({name});
    await operation.promise();

    console.log(`Deleted data asset: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: DeleteDataAsset request failed for data asset ${dataAssetId} in data product ${dataProductId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_dataproductservice_dataasset_delete]

module.exports = { deleteDataAsset };