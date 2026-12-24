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

// [START dataplex_v1_dataplexservice_asset_create]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataplexServiceClient();

/**
 * Creates an asset within a Dataplex zone.
 *
 * @param {string} locationId - The Google Cloud region where the lake and zone reside (for example, 'us-central1').
 * @param {string} lakeId - Identifier of the existing Dataplex lake (for example, 'example-lake').
 * @param {string} zoneId - Identifier of the existing Dataplex zone within the lake (for example, 'example-zone').
 * @param {string} assetId - Caller-chosen identifier for the new asset. Must start with a letter, end with a letter or number, contain only lowercase letters, numbers, and hyphens, and be between 1 and 63 characters.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} [bucketName] - Name of the Cloud Storage bucket to attach as an asset (for example, 'example-bucket').
 */
async function createAsset(locationId, lakeId, zoneId, assetId, projectId, bucketName = 'example-bucket') {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/zones/${zoneId}`;
    const asset = {
      resourceSpec: {
        type: 'STORAGE_BUCKET',
        name: `projects/${projectId}/buckets/${bucketName}`,
      },
    };

    const [operation] = await client.createAsset({
      parent,
      assetId,
      asset,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Asset created: ${response.name}`);
    if (response.createTime) {
      console.log(`Creation Date: ${response.createTime.seconds}`);
    }
    if (response.resourceSpec) {
      console.log(`Resource Name: ${response.resourceSpec.name}`);
      console.log(`Resource Type: ${response.resourceSpec.type}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Asset already exists (project=${projectId}, location=${locationId}, lake=${lakeId}, zone=${zoneId}, asset=${assetId})`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Target parent zone was not found (project=${projectId}, location=${locationId}, lake=${lakeId}, zone=${zoneId}, asset=${assetId})`);
    } else {
      console.error(`error: Failed to create asset (project=${projectId}, location=${locationId}, lake=${lakeId}, zone=${zoneId}, asset=${assetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createAsset };
// [END dataplex_v1_dataplexservice_asset_create]