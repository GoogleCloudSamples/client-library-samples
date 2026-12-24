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

// [START monitoring_v3_groupservice_group_update]
'use strict';

const {GroupServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new GroupServiceClient();

/**
 * Use the updateGroup method
 *
 * @param {string} projectId - The Google Cloud project ID where the group exists.
 * @param {string} groupId - The server-generated ID of the group to update. Sourced from an existing group (for example, via CreateGroup or ListGroups).
 */
async function updateGroup(projectId, groupId) {
  try {
    const name = `projects/${projectId}/groups/${groupId}`;

    // Retrieve the existing resource to perform a safe full-replacement update
    const [existingGroup] = await client.getGroup({name});

    // Modify the display name while retaining all other configuration
    existingGroup.displayName = `${existingGroup.displayName} Updated`;
    const group = existingGroup;

    const request = {
      group,
    };

    const [updatedGroup] = await client.updateGroup(request);
    console.log(`Group name: ${updatedGroup.name}`);
    console.log(`Display name: ${updatedGroup.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Group not found: projects/${projectId}/groups/${groupId}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid group configuration for projects/${projectId}/groups/${groupId}: ${err.message}`);
    } else {
      console.error(`error: API error updating group projects/${projectId}/groups/${groupId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateGroup };
// [END monitoring_v3_groupservice_group_update]