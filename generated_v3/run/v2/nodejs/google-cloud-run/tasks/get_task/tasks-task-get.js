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

// [START run_v2_tasks_task_get]

const {TasksClient} = require('@google-cloud/run');
const {status} = require('@grpc/grpc-js');

const client = new TasksClient();

/**
 * Use the getTask method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Cloud Run job is located.
 * @param {string} jobId - The caller-chosen ID of the Cloud Run job.
 * @param {string} executionId - The server-generated ID of the execution, obtained from an execution creation or list call.
 * @param {string} taskId - The server-assigned index or identifier of the task, obtained from a list tasks call.
 */
async function getTask(projectId, locationId, jobId, executionId, taskId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/jobs/${jobId}/executions/${executionId}/tasks/${taskId}`;

    const [task] = await client.getTask({name});

    console.log(`Retrieved task: ${task.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetTask request failed for task ${taskId} in execution ${executionId}, job ${jobId}, location ${locationId}, project ${projectId}: ${err.message}`
    );
  }
}

// [END run_v2_tasks_task_get]

module.exports = { getTask };