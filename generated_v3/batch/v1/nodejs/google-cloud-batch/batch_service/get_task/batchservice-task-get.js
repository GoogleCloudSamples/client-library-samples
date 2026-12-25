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

// [START batch_v1_batchservice_task_get]
'use strict';

const {BatchServiceClient} = require('@google-cloud/batch');

const client = new BatchServiceClient();

/**
 * Retrieves details for a specific Batch task.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Batch job was created.
 * @param {string} jobId - The unique identifier of the Job.
 * @param {string} taskGroupId - The identifier of the TaskGroup within the job.
 * @param {string} taskId - The identifier of the Task within the task group.
 */
async function getTask(projectId, locationId, jobId, taskGroupId, taskId) {
  const name = `projects/${projectId}/locations/${locationId}/jobs/${jobId}/taskGroups/${taskGroupId}/tasks/${taskId}`;

  const request = {
    name,
  };

  try {
    const [task] = await client.getTask(request);

    console.log(`Task name: ${task.name}`);
    console.log(`Task state: ${task.status?.state}`);
  } catch (err) {
    console.error(
      `error: failed to get task ${taskId} in job ${jobId} (project=${projectId}, location=${locationId}, taskGroup=${taskGroupId}): ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { getTask };
// [END batch_v1_batchservice_task_get]