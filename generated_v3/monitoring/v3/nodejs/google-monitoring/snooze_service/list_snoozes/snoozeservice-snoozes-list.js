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

// [START monitoring_v3_snoozeservice_snoozes_list]
'use strict';

const {SnoozeServiceClient} = require('@google-cloud/monitoring');

const client = new SnoozeServiceClient();

/**
 * Lists snoozes configured in a Google Cloud project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listSnoozes(projectId) {
  try {
    const parent = `projects/${projectId}`;
    const request = {
      parent,
    };

    const [snoozes] = await client.listSnoozes(request);

    console.log(`Retrieved ${snoozes.length} snooze(s):`);
    for (const snooze of snoozes) {
      console.log(`- Name: ${snooze.name}`);
      console.log(`  Display Name: ${snooze.displayName}`);
    }
  } catch (err) {
    console.error(`error: failed to list snoozes for projectId=${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { listSnoozes };
// [END monitoring_v3_snoozeservice_snoozes_list]