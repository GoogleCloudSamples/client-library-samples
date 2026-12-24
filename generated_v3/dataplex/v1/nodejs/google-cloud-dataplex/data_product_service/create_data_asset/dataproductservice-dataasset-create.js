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

// [START dataplex_v1_dataproductservice_dataasset_create]

const {DataProductServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataProductServiceClient();

/**
 * Use the createDataAsset method
 *
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} dataProductId - The ID of the parent data product.
 * @param {string} dataAssetId - The ID of the data asset to create. Must contain only lowercase letters, numbers, or hyphens, starting with a letter.
 * @param {string} datasetId - The ID of the BigQuery dataset to associate with the data asset.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function createDataAsset(locationId, dataProductId, dataAssetId, datasetId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataProducts/${dataProductId}`;
    const dataAsset = {
      resource: `//bigquery.googleapis.com/projects/${projectId}/datasets/${datasetId}`,
    };

    const [operation] = await client.createDataAsset({
      parent,
      dataAssetId,
      dataAsset,
    });
    const [response] = await operation.promise();

    console.log(`Created data asset: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the ID is unique and does not already exist: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateDataAsset failed for data asset ${dataAssetId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_dataproductservice_dataasset_create]

module.exports = { createDataAsset };