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

// [START eventarc_v1_eventarc_triggers_list]
'use strict';

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Lists Eventarc triggers in a project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or 'global' where triggers are located.
 */
async function listTriggers(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [triggers] = await client.listTriggers(request);

    console.log(`Retrieved ${triggers.length} trigger(s) in ${locationId}:`);
    for (const trigger of triggers) {
      console.log(`- Name: ${trigger.name}`);
      console.log(`  Destination: ${trigger.destination?.cloudRunService?.service || 'N/A'}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else {
      console.error(`error: API operation failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listTriggers };
// [END eventarc_v1_eventarc_triggers_list]