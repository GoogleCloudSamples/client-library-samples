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

// [START monitoring_v3_snoozeservice_snooze_update]
'use strict';

const {SnoozeServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new SnoozeServiceClient();

/**
 * Updates the display name of an existing snooze.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} snoozeId - The system-generated identifier of the snooze.
 */
async function updateSnooze(projectId, snoozeId) {
  try {
    // Specify the snooze resource name and the updated field value.
    const snooze = {
      name: `projects/${projectId}/snoozes/${snoozeId}`,
      displayName: 'Updated Snooze Display Name',
    };

    // Restrict the update operation to the display_name field.
    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updateSnooze({
      snooze,
      updateMask,
    });

    console.log(`Updated snooze: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Snooze not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Snooze interval cannot be modified if already past: ${err.message}`);
    } else {
      console.error(`Failed to update snooze: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateSnooze };
// [END monitoring_v3_snoozeservice_snooze_update]