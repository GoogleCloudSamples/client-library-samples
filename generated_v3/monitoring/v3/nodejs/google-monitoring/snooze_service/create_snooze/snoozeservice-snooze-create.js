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

// [START monitoring_v3_snoozeservice_snooze_create]

const {SnoozeServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new SnoozeServiceClient();

/**
 * Use the createSnooze method
 *
 * @param {string} alertPolicyId - The server-generated ID of the alert policy to snooze.
 * @param {string} projectId - The Google Cloud project ID where the snooze is created.
 */
async function createSnooze(alertPolicyId, projectId) {
  try {
    const parent = `projects/${projectId}`;
    const startTimeSeconds = Math.floor(Date.now() / 1000) + 60;
    const snooze = {
      displayName: 'demo-snooze',
      criteria: {
        policies: [`${parent}/alertPolicies/${alertPolicyId}`],
      },
      interval: {
        startTime: {
          seconds: startTimeSeconds,
        },
        endTime: {
          seconds: startTimeSeconds + 3600,
        },
      },
    };

    const [response] = await client.createSnooze({
      parent,
      snooze,
    });

    console.log(`Created snooze: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the alert policy exists and the alert policy ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check if a conflicting snooze already exists for the alert policy: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateSnooze request failed for alert policy ${alertPolicyId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END monitoring_v3_snoozeservice_snooze_create]

module.exports = { createSnooze };