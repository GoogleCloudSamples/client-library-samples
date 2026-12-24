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

// [START eventarc_v1_eventarc_messagebus_update]

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Updates an Eventarc message bus display name.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for the message bus.
 * @param {string} messageBusId - The ID of the message bus to update.
 */
async function updateMessageBus(projectId, locationId, messageBusId) {
  try {
    const messageBus = {
      name: `projects/${projectId}/locations/${locationId}/messageBuses/${messageBusId}`,
      displayName: 'Updated Message Bus',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [operation] = await client.updateMessageBus({
      messageBus,
      updateMask,
    });
    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Updated message bus: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: updateMessageBus failed for message bus ${messageBusId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END eventarc_v1_eventarc_messagebus_update]

module.exports = { updateMessageBus };