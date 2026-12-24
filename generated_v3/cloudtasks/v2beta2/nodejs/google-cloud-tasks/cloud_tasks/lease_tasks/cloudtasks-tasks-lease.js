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

// [START cloudtasks_v2beta2_cloudtasks_lease_tasks]

const {v2beta2} = require('@google-cloud/tasks');
const {status} = require('@grpc/grpc-js');

const client = new v2beta2.CloudTasksClient();

/**
 * Use the leaseTasks method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} queueId - The ID of the pull queue from which tasks are leased.
 */
async function leaseTasks(projectId, locationId, queueId) {
  try {
    // Set the lease duration to hold tasks before they become available again.
    const leaseDuration = {
      seconds: 600,
    };
    // Construct the parent queue path from project, location, and queue identifiers.
    const parent = client.queuePath(projectId, locationId, queueId);
    // Specify the maximum number of tasks to lease in this request.
    const maxTasks = 10;
    // Request full task details including the pull message payload.
    const responseView = 'FULL';

    const request = {
      parent,
      maxTasks,
      leaseDuration,
      responseView,
    };

    const [response] = await client.leaseTasks(request);

    const tasks = response.tasks || [];
    console.log(`Leased ${tasks.length} task(s).`);
    for (const task of tasks) {
      console.log(`Task: ${task.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the necessary access permissions are configured: ${err.message}`
      );
    } else {
      console.error(
        `Error: LeaseTasks request failed for queue ${queueId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudtasks_v2beta2_cloudtasks_lease_tasks]

module.exports = { leaseTasks };