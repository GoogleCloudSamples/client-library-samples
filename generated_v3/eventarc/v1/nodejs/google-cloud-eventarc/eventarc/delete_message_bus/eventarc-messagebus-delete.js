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

// [START eventarc_v1_eventarc_messagebus_delete]

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Use the deleteMessageBus method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region.
 * @param {string} messageBusId - The user-provided ID of the message bus.
 */
async function deleteMessageBus(projectId, locationId, messageBusId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/messageBuses/${messageBusId}`;

    const [operation] = await client.deleteMessageBus({name});
    await operation.promise();

    console.log(`Deleted message bus: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteMessageBus request failed for message bus ${messageBusId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END eventarc_v1_eventarc_messagebus_delete]

module.exports = { deleteMessageBus };