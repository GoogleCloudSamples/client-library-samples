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

// [START pubsub_v1_publisher_topic_create]

const {PublisherClient} = require('@google-cloud/pubsub-api');
const {status} = require('@grpc/grpc-js');

const client = new PublisherClient();

/**
 * Use the createTopic method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} topicId - The ID of the topic to create.
 */
async function createTopic(projectId, topicId) {
  try {
    const name = `projects/${projectId}/topics/${topicId}`;

    const [topic] = await client.createTopic({name});
    console.log(`Created topic: ${topic.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the topic identifier is unique or reference the existing topic: ${err.message}`
      );
    } else {
      console.error(
        `Error: createTopic request failed for topic ${topicId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END pubsub_v1_publisher_topic_create]

module.exports = { createTopic };