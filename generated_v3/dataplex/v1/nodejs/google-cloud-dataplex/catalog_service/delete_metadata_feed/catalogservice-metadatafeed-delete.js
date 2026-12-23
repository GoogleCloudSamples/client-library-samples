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

// [START dataplex_v1_catalogservice_metadatafeed_delete]

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the deleteMetadataFeed method
 *
 * @param {string} locationId - The Google Cloud region where the metadata feed is located.
 * @param {string} metadataFeedId - The ID of the metadata feed to delete.
 * @param {string} projectId - The Google Cloud project ID containing the metadata feed.
 */
async function deleteMetadataFeed(locationId, metadataFeedId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/metadataFeeds/${metadataFeedId}`;

    const [operation] = await client.deleteMetadataFeed({name});
    await operation.promise();

    console.log(`Deleted metadata feed: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: DeleteMetadataFeed request failed for metadata feed ${metadataFeedId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_catalogservice_metadatafeed_delete]

module.exports = { deleteMetadataFeed };