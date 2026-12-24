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

// [START livestream_v1_livestreamservice_stop_distribution]
'use strict';

const {LivestreamServiceClient} = require('@google-cloud/livestream');
const {status} = require('@grpc/grpc-js');

const client = new LivestreamServiceClient();

/**
 * Stops distribution on an existing channel.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the channel is located (for example, 'us-central1').
 * @param {string} channelId - The caller-chosen ID of the existing channel (for example, 'example-channel-id'). Must be 1-63 characters matching '^[a-z0-9]([a-z0-9-]{0,61}[a-z0-9])?$'.
 */
async function stopDistribution(projectId, locationId, channelId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/channels/${channelId}`;

    const [operation] = await client.stopDistribution({name});
    const [response] = await operation.promise();

    console.log(`Stopped distribution for channel: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Channel not found (projectId=${projectId}, locationId=${locationId}, channelId=${channelId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Channel is not in a valid state to stop distribution (projectId=${projectId}, locationId=${locationId}, channelId=${channelId}): ${err.message}`);
    } else {
      console.error(`error: Failed to stop distribution (projectId=${projectId}, locationId=${locationId}, channelId=${channelId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { stopDistribution };
// [END livestream_v1_livestreamservice_stop_distribution]