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

// [START cloudtasks_v2_cloudtasks_run_task]

const {CloudTasksClient} = require('@google-cloud/tasks');
const {status} = require('@grpc/grpc-js');

const client = new CloudTasksClient();

/**
 * Use the runTask method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the queue and task are located (for example, 'us-central1').
 * @param {string} queueId - The caller-specified ID of the queue containing the task.
 * @param {string} taskId - The ID of the task to run, which is caller-specified or server-generated upon task creation.
 */
async function runTask(projectId, locationId, queueId, taskId) {
  try {
    const name = client.taskPath(projectId, locationId, queueId, taskId);

    // Force immediate execution of the specified task
    const [response] = await client.runTask({name});
    console.log(`Ran task: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the task exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the task has not already completed or permanently failed: ${err.message}`
      );
    } else {
      console.error(
        `Error: RunTask request failed for task ${taskId} in queue ${queueId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudtasks_v2_cloudtasks_run_task]

module.exports = { runTask };