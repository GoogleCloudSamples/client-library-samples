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

// [START dataplex_v1_dataplexservice_task_create]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataplexServiceClient();

/**
 * Creates a Dataplex task within a lake.
 *
 * @param {string} locationId - The Google Cloud region where the lake is located (for example, 'us-central1').
 * @param {string} lakeId - The ID of the parent Dataplex Lake (for example, 'example-lake').
 * @param {string} taskId - The ID of the task to create. Caller-chosen; use only lowercase letters, numbers, and hyphens (for example, 'example-task').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} serviceAccount - The service account email used to execute the task.
 */
async function createTask(locationId, lakeId, taskId, projectId, serviceAccount) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}`;
    const task = {
      triggerSpec: {
        type: 'ON_DEMAND',
      },
      executionSpec: {
        serviceAccount,
        args: {
          output_location: 'gs://example-dataplex-output/output',
        },
      },
      spark: {
        sqlScript: 'SELECT 1;',
      },
    };

    const request = {
      parent,
      taskId,
      task,
    };

    const [operation] = await client.createTask(request);
    const [response] = await operation.promise();

    console.log(`Task created: ${response.name}`);
    console.log(`Task ID: ${taskId}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime) {
      console.log(`Create Time: ${response.createTime.seconds}`);
    }
    console.log(`Trigger Type: ${response.triggerSpec?.type}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Task ${taskId} already exists in project=${projectId} location=${locationId} lake=${lakeId}: ${err.message}`);
    } else {
      console.error(`error: Failed to create task ${taskId} in project=${projectId} location=${locationId} lake=${lakeId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createTask };
// [END dataplex_v1_dataplexservice_task_create]