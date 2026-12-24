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

// [START dataplex_v1_dataplexservice_task_get]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataplexServiceClient();

/**
 * Use the getTask method
 *
 * @param {string} locationId - The Google Cloud region where the lake and task are located (for example, 'us-central1').
 * @param {string} lakeId - The ID of the Lake containing the task (for example, 'example-lake-id').
 * @param {string} taskId - The ID of the Task to retrieve (for example, 'example-task-id').
 * @param {string} projectId - The Google Cloud project ID containing the Dataplex task.
 */
async function getTask(locationId, lakeId, taskId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/tasks/${taskId}`;

    const [task] = await client.getTask({name});

    console.log(`Task: ${task.name}`);
    console.log(`State: ${task.state}`);
    console.log(`Execution spec type: ${task.executionSpec ? task.executionSpec.trigger : 'N/A'}`);
    return task;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Task was not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while retrieving task: ${err.message}`);
    } else {
      console.error(`Failed to retrieve task: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getTask };
// [END dataplex_v1_dataplexservice_task_get]