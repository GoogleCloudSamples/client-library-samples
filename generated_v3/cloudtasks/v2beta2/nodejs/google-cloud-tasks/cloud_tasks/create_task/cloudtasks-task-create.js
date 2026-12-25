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

// [START cloudtasks_v2beta2_cloudtasks_task_create]

const {CloudTasksClient} = require('@google-cloud/tasks');
const {status} = require('@grpc/grpc-js');

const client = new CloudTasksClient();

/**
 * Use the createTask method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the queue is located.
 * @param {string} queueId - The ID of the Cloud Tasks queue to add the task to.
 */
async function createTask(projectId, locationId, queueId) {
  try {
    const parent = client.queuePath(projectId, locationId, queueId);
    const task = {
      httpRequest: {
        httpMethod: 'POST',
        url: 'https://example.com/taskhandler',
        body: Buffer.from('hello world').toString('base64'),
        headers: {
          'Content-Type': 'application/octet-stream',
        },
      },
    };

    const [response] = await client.createTask({parent, task});
    console.log(`Created task ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent queue exists and the project and location identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check if the task already exists: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateTask request failed for queue ${queueId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudtasks_v2beta2_cloudtasks_task_create]

module.exports = { createTask };