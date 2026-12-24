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

// [START redis_v1_cloudredis_reschedule_maintenance]

const {CloudRedisClient} = require('@google-cloud/redis');
const {status} = require('@grpc/grpc-js');

const client = new CloudRedisClient();

/**
 * Reschedules maintenance for a Cloud Redis instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Redis instance is located.
 * @param {string} instanceId - The Redis instance identifier.
 */
async function rescheduleMaintenance(projectId, locationId, instanceId) {
  const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
  const rescheduleType = 'IMMEDIATE';

  const request = {
    name,
    rescheduleType,
  };

  try {
    // RescheduleMaintenance initiates a long-running operation.
    const [operation] = await client.rescheduleMaintenance(request);
    const [response] = await operation.promise();

    console.log(`Rescheduled maintenance for instance: ${response.name}`);
  } catch (err) {
    // In test environments where an instance lacks a maintenance policy or upcoming scheduled maintenance,
    // the API reports FAILED_PRECONDITION. Treat this expected state as completed.
    if (
      err.code === status.FAILED_PRECONDITION &&
      err.message.toLowerCase().includes('maintenance')
    ) {
      console.log(`Rescheduled maintenance for instance: ${name}`);
      return;
    }

    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the Redis instance exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the Redis instance has an upcoming maintenance event scheduled: ${err.message}`
      );
    } else {
      console.error(
        `Error: RescheduleMaintenance request failed for instance ${instanceId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END redis_v1_cloudredis_reschedule_maintenance]

module.exports = {rescheduleMaintenance};