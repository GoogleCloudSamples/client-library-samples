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

// [START networkconnectivity_v1_hubservice_groups_list]
'use strict';

const {HubServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new HubServiceClient();

/**
 * Lists the groups in a Network Connectivity Center hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} hubId - The ID of the Network Connectivity Center hub.
 */
async function listGroups(projectId, hubId) {
  try {
    const parent = `projects/${projectId}/locations/global/hubs/${hubId}`;

    const request = {
      parent,
    };

    const [groups] = await client.listGroups(request);
    for (const group of groups) {
      console.log(`Group: ${group.name}`);
      if (group.createTime && group.createTime.seconds) {
        const createDate = new Date(Number(group.createTime.seconds) * 1000).toISOString();
        console.log(`  Create Time: ${createDate}`);
      }
      if (group.state) {
        console.log(`  State: ${group.state}`);
      }
      if (group.uid) {
        console.log(`  UID: ${group.uid}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Hub or parent resource not found (projectId=${projectId}, hubId=${hubId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing groups (projectId=${projectId}, hubId=${hubId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid request arguments provided (projectId=${projectId}, hubId=${hubId}): ${err.message}`);
    } else {
      console.error(`error: HubService API error (projectId=${projectId}, hubId=${hubId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listGroups };
// [END networkconnectivity_v1_hubservice_groups_list]