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

// [START livestream_v1_livestreamservice_asset_create]
'use strict';

const {LivestreamServiceClient} = require('@google-cloud/livestream');

const client = new LivestreamServiceClient();

/**
 * Creates an asset in the Live Stream service.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Live Stream resources are located (for example, 'us-central1').
 * @param {string} assetId - A caller-chosen unique identifier for the asset. Must be 1-63 characters, start and end with a lowercase letter or digit, and contain only lowercase letters, digits, and hyphens (regex: '^[a-z0-9]([a-z0-9-]{0,61}[a-z0-9])?$'). Example: 'example-asset-1'.
 */
async function createAsset(projectId, locationId, assetId) {
  const asset = {
    image: {
      uri: `gs://${projectId}-livestream-assets/example.png`,
    },
  };
  const parent = `projects/${projectId}/locations/${locationId}`;

  try {
    const [operation] = await client.createAsset({
      parent,
      assetId,
      asset,
    });

    const [response] = await operation.promise();
    console.log(`Asset created: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(
        `Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
    console.log(`Asset state: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to create asset ${assetId} in project ${projectId} location ${locationId}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = {createAsset};
// [END livestream_v1_livestreamservice_asset_create]