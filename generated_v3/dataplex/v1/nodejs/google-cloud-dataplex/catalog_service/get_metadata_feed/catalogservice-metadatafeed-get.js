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

// [START dataplex_v1_catalogservice_metadatafeed_get]

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the getMetadataFeed method
 *
 * @param {string} locationId - The Google Cloud region where the metadata feed is located (for example, 'us-central1').
 * @param {string} metadataFeedId - The ID of the metadata feed to retrieve.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getMetadataFeed(locationId, metadataFeedId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/metadataFeeds/${metadataFeedId}`;

    const request = {
      name,
    };

    const [metadataFeed] = await client.getMetadataFeed(request);
    console.log(`Retrieved metadata feed: ${metadataFeed.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetMetadataFeed request failed for metadata feed ${metadataFeedId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_catalogservice_metadatafeed_get]

module.exports = { getMetadataFeed };