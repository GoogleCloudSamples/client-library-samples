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

// [START monitoring_v3_groupservice_groups_list]

const {GroupServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new GroupServiceClient();

/**
 * Use the listGroups method
 *
 * @param {string} projectId - The Google Cloud project ID to list groups from.
 */
async function listGroups(projectId) {
  try {
    const name = `projects/${projectId}`;
    const request = {
      name,
    };

    const [groups] = await client.listGroups(request);
    for (const group of groups) {
      console.log(`Group: ${group.displayName} (${group.name})`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the project exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListGroups request failed for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END monitoring_v3_groupservice_groups_list]

module.exports = { listGroups };