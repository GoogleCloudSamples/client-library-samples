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

// [START livestream_v1_livestreamservice_channels_list]
'use strict';

const {LivestreamServiceClient} = require('@google-cloud/livestream');
const {status} = require('@grpc/grpc-js');

const client = new LivestreamServiceClient();

/**
 * Use the listChannels method to list livestream channels.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the livestream resources are located (for example, 'us-central1').
 */
async function listChannels(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
    };

    const [channels] = await client.listChannels(request);

    if (channels.length === 0) {
      console.log(`No channels found in ${parent}`);
      return;
    }

    for (const channel of channels) {
      const createTime =
        channel.createTime && channel.createTime.seconds
          ? new Date(Number(channel.createTime.seconds) * 1000).toISOString()
          : 'N/A';
      const outputUri = channel.output && channel.output.uri ? channel.output.uri : 'N/A';
      console.log(`Channel: ${channel.name}`);
      console.log(`Creation Date: ${createTime}`);
      console.log(`Output URI: ${outputUri}`);
      console.log(`Streaming State: ${channel.streamingState}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: API error (${err.code}) for ${projectId}/${locationId}: ${err.message}`);
    } else {
      console.error(`error: Unexpected error for ${projectId}/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listChannels };
// [END livestream_v1_livestreamservice_channels_list]