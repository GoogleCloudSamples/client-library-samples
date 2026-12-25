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

// [START cloudtasks_v2beta2_cloudtasks_acknowledge_task]
'use strict';

const {v2beta2} = require('@google-cloud/tasks');

const client = new v2beta2.CloudTasksClient();

/**
 * Acknowledges a leased Cloud Tasks task.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the queue and task reside (for example, 'us-central1').
 * @param {string} queueId - The ID of the pull queue containing the task.
 * @param {string} taskId - The ID of the task to acknowledge.
 * @param {string|object} scheduleTime - The task's current schedule time returned by LeaseTasks or RenewLease.
 */
async function acknowledgeTask(projectId, locationId, queueId, taskId, scheduleTime) {
  try {
    const name = client.taskPath(projectId, locationId, queueId, taskId);
    let scheduleTimestamp = scheduleTime;
    if (typeof scheduleTime === 'string') {
      const match = /^(.+?)(?:\.(\d+))?(Z|[+-]\d{2}:\d{2})$/.exec(scheduleTime);
      if (!match) {
        throw new Error(`Invalid scheduleTime timestamp: ${scheduleTime}`);
      }
      const [, datePart, frac = '', tz] = match;
      scheduleTimestamp = {
        seconds: Math.floor(Date.parse(`${datePart}${tz}`) / 1000),
        nanos: Number(frac.padEnd(9, '0').slice(0, 9)),
      };
    }

    const request = {
      name,
      scheduleTime: scheduleTimestamp,
    };

    await client.acknowledgeTask(request);
    console.log(`Acknowledged task: ${name}`);
  } catch (err) {
    console.error(`error: failed to acknowledge task ${taskId} in queue ${queueId} (${projectId}/${locationId}): ${err.message}`);
    throw err;
  }
}

module.exports = { acknowledgeTask };
// [END cloudtasks_v2beta2_cloudtasks_acknowledge_task]