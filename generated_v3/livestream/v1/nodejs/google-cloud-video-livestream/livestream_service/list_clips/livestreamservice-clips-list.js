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

// [START livestream_v1_livestreamservice_clips_list]

const {LivestreamServiceClient} = require('@google-cloud/livestream');
const {status} = require('@grpc/grpc-js');

const client = new LivestreamServiceClient();

/**
 * Lists clips for a given channel.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} channelId - The identifier of the Live Stream channel.
 */
async function listClips(projectId, locationId, channelId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/channels/${channelId}`;
    const request = {
      parent,
    };

    const [clips] = await client.listClips(request);
    console.log('Clips:');
    for (const clip of clips) {
      console.log(`Clip: ${clip.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the channel exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListClips request failed for channel ${channelId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END livestream_v1_livestreamservice_clips_list]

module.exports = { listClips };