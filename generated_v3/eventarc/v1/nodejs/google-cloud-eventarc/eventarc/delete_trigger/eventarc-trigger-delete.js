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

// [START eventarc_v1_eventarc_trigger_delete]

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Use the deleteTrigger method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the trigger is located (for example, us-central1 or global).
 * @param {string} triggerId - The user-provided ID of the trigger to delete.
 */
async function deleteTrigger(projectId, locationId, triggerId) {
  try {
    const name = client.triggerPath(projectId, locationId, triggerId);

    const [operation] = await client.deleteTrigger({name});
    await operation.promise();

    console.log(`Deleted trigger: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: deleteTrigger request failed for trigger ${triggerId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END eventarc_v1_eventarc_trigger_delete]

module.exports = { deleteTrigger };