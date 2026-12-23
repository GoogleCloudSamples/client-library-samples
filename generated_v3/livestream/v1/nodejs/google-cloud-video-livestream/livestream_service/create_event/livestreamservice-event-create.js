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

// [START livestream_v1_livestreamservice_event_create]
'use strict';

const {LivestreamServiceClient} = require('@google-cloud/livestream');
const {status} = require('@grpc/grpc-js');

const client = new LivestreamServiceClient();

/**
 * Creates an event on a live stream channel.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} channelId - ID of the Channel (for example, 'example-channel-id')
 * @param {string} eventId - ID of the Event (for example, 'example-event-id')
 */
async function createEvent(projectId, locationId, channelId, eventId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/channels/${channelId}`;
    const event = {
      executeNow: true,
      adBreak: {
        duration: {
          seconds: 30,
        },
      },
    };

    const request = {
      parent,
      eventId,
      event,
    };

    const [response] = await client.createEvent(request);
    console.log(`Created event: ${response.name}`);
    console.log(`Execute now: ${response.executeNow}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: event already exists (project=${projectId}, location=${locationId}, channel=${channelId}, event=${eventId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: parent channel not found (project=${projectId}, location=${locationId}, channel=${channelId}, event=${eventId}): ${err.message}`);
    } else {
      console.error(`error: failed to create event (project=${projectId}, location=${locationId}, channel=${channelId}, event=${eventId}, code=${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createEvent };
// [END livestream_v1_livestreamservice_event_create]