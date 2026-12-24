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

// [START dataplex_v1_catalogservice_metadatafeed_create]
'use strict';

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Creates a metadata feed in Dataplex Catalog.
 *
 * @param {string} locationId - The Google Cloud region where the metadata feed is created.
 * @param {string} metadataFeedId - The ID of the metadata feed to create. Must contain only lowercase letters, numbers, and hyphens, and start with a letter.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} topicId - The Pub/Sub topic ID that receives metadata change notifications.
 */
async function createMetadataFeed(locationId, metadataFeedId, projectId, topicId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const metadataFeed = {
      scope: {
        projects: [`projects/${projectId}`],
      },
      pubsubTopic: `projects/${projectId}/topics/${topicId}`,
    };

    // Initialize the long-running operation to create the metadata feed
    const [operation] = await client.createMetadataFeed({
      parent,
      metadataFeedId,
      metadataFeed,
    });

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Created metadata feed: ${response.name}`);
    if (response.pubsubTopic) {
      console.log(`Pub/Sub topic: ${response.pubsubTopic}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Metadata feed already exists (projectId=${projectId}, locationId=${locationId}, metadataFeedId=${metadataFeedId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, metadataFeedId=${metadataFeedId}, topicId=${topicId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, metadataFeedId=${metadataFeedId}, topicId=${topicId}): ${err.message}`);
    } else {
      console.error(`error: API error (projectId=${projectId}, locationId=${locationId}, metadataFeedId=${metadataFeedId}, topicId=${topicId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createMetadataFeed };
// [END dataplex_v1_catalogservice_metadatafeed_create]