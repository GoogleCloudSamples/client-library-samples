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

// [START eventarc_v1_eventarc_channel_update]

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Use the updateChannel method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the channel.
 * @param {string} channelId - The identifier of the channel to update.
 */
async function updateChannel(projectId, locationId, channelId) {
  try {
    const channel = {
      name: `projects/${projectId}/locations/${locationId}/channels/${channelId}`,
      labels: {
        env: 'test',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    const [operation] = await client.updateChannel({
      channel,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated channel: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the channel exists and the channel ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateChannel request failed for channel ${channelId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END eventarc_v1_eventarc_channel_update]

module.exports = { updateChannel };