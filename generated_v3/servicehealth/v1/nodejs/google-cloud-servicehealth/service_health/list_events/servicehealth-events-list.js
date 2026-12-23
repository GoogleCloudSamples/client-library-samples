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

// [START servicehealth_v1_servicehealth_events_list]
'use strict';

const {ServiceHealthClient} = require('@google-cloud/servicehealth');
const {status} = require('@grpc/grpc-js');

/**
 * Lists Service Health events in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location to retrieve events from (for example, 'global').
 */
async function listEvents(projectId, locationId) {
  const client = new ServiceHealthClient();
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [events] = await client.listEvents(request);

    console.log(`Found ${events.length} event(s).`);
    for (const event of events) {
      console.log(`Name: ${event.name}`);
      console.log(`  Category: ${event.category}`);
      console.log(`  Detailed State: ${event.detailedState}`);
      console.log(`  State: ${event.state}`);
    }
  } catch (err) {
    if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing Service Health events for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    } else {
      console.error(`error: Service Health API error [${err.code}] for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    }
    throw err;
  } finally {
    await client.close();
  }
}

module.exports = { listEvents };
// [END servicehealth_v1_servicehealth_events_list]