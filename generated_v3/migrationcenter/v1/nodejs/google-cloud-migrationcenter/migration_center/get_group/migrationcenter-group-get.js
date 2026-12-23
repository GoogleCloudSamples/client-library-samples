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

// [START migrationcenter_v1_migrationcenter_group_get]
'use strict';

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');
const {status} = require('@grpc/grpc-js');

const client = new MigrationCenterClient();

/**
 * Retrieves a Migration Center group.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the group is located.
 * @param {string} groupId - The ID of the Migration Center group to retrieve.
 */
async function getGroup(projectId, locationId, groupId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/groups/${groupId}`;
    const request = {
      name,
    };

    const [group] = await client.getGroup(request);

    console.log(`Group retrieved: ${group.name}`);
    console.log(`Display name: ${group.displayName}`);
    console.log(`Description: ${group.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Group not found (projectId=${projectId}, locationId=${locationId}, groupId=${groupId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing group (projectId=${projectId}, locationId=${locationId}, groupId=${groupId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API error [${err.code}] (projectId=${projectId}, locationId=${locationId}, groupId=${groupId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (projectId=${projectId}, locationId=${locationId}, groupId=${groupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getGroup };
// [END migrationcenter_v1_migrationcenter_group_get]