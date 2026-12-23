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

// [START dataplex_v1_dataplexservice_task_delete]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');

const client = new DataplexServiceClient();

/**
 * Deletes a Dataplex task.
 *
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} lakeId - ID of the Lake (for example, 'example-lake-id')
 * @param {string} taskId - ID of the Task (for example, 'example-task-id')
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteTask(locationId, lakeId, taskId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/tasks/${taskId}`;
    const [operation] = await client.deleteTask({name});
    await operation.promise();
    console.log(`Deleted task: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete task (project_id=${projectId}, location_id=${locationId}, lake_id=${lakeId}, task_id=${taskId}): ${err.message}`,
    );
    throw err;
  }
}

module.exports = { deleteTask };
// [END dataplex_v1_dataplexservice_task_delete]