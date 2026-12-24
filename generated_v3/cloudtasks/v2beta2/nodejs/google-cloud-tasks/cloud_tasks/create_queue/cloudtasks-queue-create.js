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

// [START cloudtasks_v2beta2_cloudtasks_queue_create]

const {CloudTasksClient} = require('@google-cloud/tasks');
const {status} = require('@grpc/grpc-js');

const client = new CloudTasksClient();

/**
 * Use the createQueue method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} queueId - The ID of the queue to create (for example, 'sample-queue').
 */
async function createQueue(projectId, locationId, queueId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const queue = {
      name: `projects/${projectId}/locations/${locationId}/queues/${queueId}`,
    };

    const [response] = await client.createQueue({
      parent,
      queue,
    });

    console.log(`Created queue: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the queue ID is unique within the project and location: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateQueue request failed for queue ${queueId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudtasks_v2beta2_cloudtasks_queue_create]

module.exports = { createQueue };