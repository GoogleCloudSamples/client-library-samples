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

// [START eventarc_v1_eventarc_trigger_update]
'use strict';

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Updates an Eventarc trigger.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the trigger (for example, 'us-central1' or 'global').
 * @param {string} triggerId - The user-provided identifier of the trigger.
 */
async function updateTrigger(projectId, locationId, triggerId) {
  try {
    const trigger = {
      name: client.triggerPath(projectId, locationId, triggerId),
      labels: {
        updated: 'true',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    // UpdateTrigger initiates a long-running operation
    const [operation] = await client.updateTrigger({
      trigger,
      updateMask,
    });

    const [response] = await operation.promise();
    console.log(`Updated trigger: ${response.name}`);
    console.log(`Trigger UID: ${response.uid}`);
    if (response.createTime) {
      console.log(`Creation date: ${response.createTime.seconds}`);
    }
    console.log(`Labels: ${JSON.stringify(response.labels)}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: trigger not found for project=${projectId} location=${locationId} trigger=${triggerId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed for project=${projectId} location=${locationId} trigger=${triggerId}: ${err.message}`);
    } else {
      console.error(`error: update trigger failed for project=${projectId} location=${locationId} trigger=${triggerId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateTrigger };
// [END eventarc_v1_eventarc_trigger_update]