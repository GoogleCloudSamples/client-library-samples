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

// [START vmmigration_v1_vmmigration_group_update]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Use the updateGroup method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region.
 * @param {string} groupId - The caller-chosen ID of the group to update.
 */
async function updateGroup(projectId, locationId, groupId) {
  try {
    const group = {
      name: `projects/${projectId}/locations/${locationId}/groups/${groupId}`,
      description: 'updated description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateGroup({
      group,
      updateMask,
    });

    const [response] = await operation.promise();
    console.log(`Updated group: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: UpdateGroup request failed for group ${groupId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END vmmigration_v1_vmmigration_group_update]

module.exports = { updateGroup };