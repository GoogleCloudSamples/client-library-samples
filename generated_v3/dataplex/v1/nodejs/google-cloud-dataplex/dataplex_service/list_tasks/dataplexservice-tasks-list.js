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

// [START dataplex_v1_dataplexservice_tasks_list]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataplexServiceClient();

/**
 * Lists tasks in a Dataplex lake.
 *
 * @param {string} locationId - The Google Cloud region where the Dataplex lake is located (for example, 'us-central1').
 * @param {string} lakeId - The identifier of the Dataplex lake whose tasks are to be listed.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listTasks(locationId, lakeId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}`;
    const [tasks] = await client.listTasks({parent});

    for (const task of tasks) {
      console.log(`Task: ${task.name}`);
      console.log(`State: ${task.state}`);
      console.log(`Creation time: ${task.createTime?.seconds}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, lakeId=${lakeId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, lakeId=${lakeId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Dataplex listTasks failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}, lakeId=${lakeId}): ${err.message}`);
    } else {
      console.error(`error: Dataplex listTasks failed (projectId=${projectId}, locationId=${locationId}, lakeId=${lakeId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listTasks };
// [END dataplex_v1_dataplexservice_tasks_list]