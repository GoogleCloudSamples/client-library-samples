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

// [START dataplex_v1_dataproductservice_dataasset_update]
'use strict';

const {DataProductServiceClient} = require('@google-cloud/dataplex');

const client = new DataProductServiceClient({fallback: 'rest'});

/**
 * Updates labels on an existing data asset within a Dataplex data product.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dataplex location ID (for example, 'us-central1').
 * @param {string} dataProductId - The ID of the parent data product.
 * @param {string} dataAssetId - The ID of the data asset to update.
 */
async function updateDataAsset(projectId, locationId, dataProductId, dataAssetId) {
  try {
    const dataAsset = {
      name: `projects/${projectId}/locations/${locationId}/dataProducts/${dataProductId}/dataAssets/${dataAssetId}`,
      labels: {
        status: 'active',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    const [operation] = await client.updateDataAsset({
      dataAsset,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.createTime) {
      const createTime = response.createTime.seconds
        ? new Date(Number(response.createTime.seconds) * 1000).toISOString()
        : response.createTime;
      console.log(`Creation Date: ${createTime}`);
    }
    console.log(`Labels: ${JSON.stringify(response.labels || {})}`);
    if (response.resource) {
      console.log(`Resource: ${response.resource}`);
    }
    if (response.uid) {
      console.log(`UID: ${response.uid}`);
    }
  } catch (err) {
    console.error(
      `error: failed to update data asset ${dataAssetId} in data product ${dataProductId} (project=${projectId}, location=${locationId}): ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { updateDataAsset };
// [END dataplex_v1_dataproductservice_dataasset_update]