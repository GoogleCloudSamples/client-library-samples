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

// [START monitoring_v3_groupservice_groupmembers_list]

const {GroupServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new GroupServiceClient();

/**
 * Use the listGroupMembers method
 *
 * @param {string} groupId - The server-generated ID of the group whose members to list.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listGroupMembers(groupId, projectId) {
  try {
    const name = client.projectGroupPath(projectId, groupId);
    const request = {
      name,
    };

    const [members] = await client.listGroupMembers(request);

    console.log(`Retrieved ${members.length} member(s) for group ${groupId}:`);
    for (const member of members) {
      console.log(`- Monitored resource type: ${member.type}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListGroupMembers request failed for group ${groupId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END monitoring_v3_groupservice_groupmembers_list]

module.exports = { listGroupMembers };