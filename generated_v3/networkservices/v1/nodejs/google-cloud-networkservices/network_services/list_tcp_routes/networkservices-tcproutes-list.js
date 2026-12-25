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

// [START networkservices_v1_networkservices_tcproutes_list]

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Lists TCP routes in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or 'global' location.
 */
async function listTcpRoutes(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [tcpRoutes] = await client.listTcpRoutes({parent});

    for (const tcpRoute of tcpRoutes) {
      console.log(`TCP Route: ${tcpRoute.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the location exists and the project ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListTcpRoutes request failed for location ${locationId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END networkservices_v1_networkservices_tcproutes_list]

module.exports = { listTcpRoutes };