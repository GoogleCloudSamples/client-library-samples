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

// [START cloudtasks_v2_cloudtasks_test_iam_permissions]

const {CloudTasksClient} = require('@google-cloud/tasks');
const {status} = require('@grpc/grpc-js');

const client = new CloudTasksClient();

/**
 * Use the testIamPermissions method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the queue is hosted.
 * @param {string} queueId - The ID of the queue to test permissions for.
 */
async function testIamPermissions(projectId, locationId, queueId) {
  try {
    const permissions = [
      'cloudtasks.queues.get',
      'cloudtasks.queues.getIamPolicy',
    ];
    const resource = `projects/${projectId}/locations/${locationId}/queues/${queueId}`;

    const request = {
      resource,
      permissions,
    };

    const [response] = await client.testIamPermissions(request);
    console.log(`Allowed permissions: ${(response.permissions || []).join(', ')}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: TestIamPermissions request failed for queue ${queueId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudtasks_v2_cloudtasks_test_iam_permissions]

module.exports = { testIamPermissions };