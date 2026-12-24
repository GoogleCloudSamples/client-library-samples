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

// [START livestream_v1_livestreamservice_events_list]
'use strict';

const {LivestreamServiceClient} = require('@google-cloud/livestream');
const {status} = require('@grpc/grpc-js');

const client = new LivestreamServiceClient();

/**
 * Lists events for a Live Stream channel.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} channelId - The ID of the channel whose events are being listed. Must be 1-63 characters, begin and end with a lowercase letter or number, and contain only lowercase letters, numbers, and hyphens.
 */
async function listEvents(projectId, locationId, channelId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/channels/${channelId}`;

    const [events] = await client.listEvents({
      parent,
    });

    console.log(`Listed ${events.length} event(s) for channel ${channelId}:`);
    for (const event of events) {
      console.log(`- Name: ${event.name}`);
      console.log(`  State: ${event.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Channel not found (projectId=${projectId}, locationId=${locationId}, channelId=${channelId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, channelId=${channelId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, channelId=${channelId}): ${err.message}`);
    } else {
      console.error(`error: Livestream API error ${err.code} (projectId=${projectId}, locationId=${locationId}, channelId=${channelId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listEvents };
// [END livestream_v1_livestreamservice_events_list]