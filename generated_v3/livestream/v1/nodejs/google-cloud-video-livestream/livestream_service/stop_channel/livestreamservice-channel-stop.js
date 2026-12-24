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

// [START livestream_v1_livestreamservice_stop_channel]
'use strict';

const {LivestreamServiceClient} = require('@google-cloud/livestream');
const {status} = require('@grpc/grpc-js');

const client = new LivestreamServiceClient();

/**
 * Stops a running channel.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} channelId - ID of the Channel to stop (for example, 'example-channel-id'). The channel must currently be running.
 */
async function stopChannel(projectId, locationId, channelId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/channels/${channelId}`;

    const [operation] = await client.stopChannel({name});
    await operation.promise();

    console.log(`Stopped channel: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: channel not found (projectId=${projectId}, locationId=${locationId}, channelId=${channelId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: channel is not in a valid state to be stopped (projectId=${projectId}, locationId=${locationId}, channelId=${channelId}): ${err.message}`);
    } else {
      console.error(`error: failed to stop channel (projectId=${projectId}, locationId=${locationId}, channelId=${channelId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { stopChannel };
// [END livestream_v1_livestreamservice_stop_channel]