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

// [START batch_v1alpha_batchservice_task_get]

const {BatchServiceClient} = require('@google-cloud/batch');
const {status} = require('@grpc/grpc-js');

const client = new BatchServiceClient();

/**
 * Use the getTask method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location of the Batch job.
 * @param {string} jobId - The Batch job identifier.
 * @param {string} taskGroupId - The task group identifier within the job.
 * @param {string} taskId - The task identifier or index within the task group.
 */
async function getTask(projectId, locationId, jobId, taskGroupId, taskId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/jobs/${jobId}/taskGroups/${taskGroupId}/tasks/${taskId}`;

    const [task] = await client.getTask({name});

    console.log(`Task name: ${task.name}`);
    console.log(`Task status: ${task.status?.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: getTask failed for task ${taskId} in task group ${taskGroupId}, job ${jobId}, location ${locationId}, project ${projectId}: ${err.message}`
    );
  }
}

// [END batch_v1alpha_batchservice_task_get]

module.exports = { getTask };