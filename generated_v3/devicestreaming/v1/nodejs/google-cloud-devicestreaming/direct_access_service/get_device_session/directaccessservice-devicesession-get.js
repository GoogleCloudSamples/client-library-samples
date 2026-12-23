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

// [START devicestreaming_v1_directaccessservice_devicesession_get]

const {DirectAccessServiceClient} = require('@google-cloud/devicestreaming');
const {status} = require('@grpc/grpc-js');

const client = new DirectAccessServiceClient();

/**
 * Retrieves details of an existing device session.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} deviceSessionId - The identifier of the DeviceSession.
 */
async function getDeviceSession(projectId, deviceSessionId) {
  try {
    const name = `projects/${projectId}/deviceSessions/${deviceSessionId}`;
    const [response] = await client.getDeviceSession({name});

    console.log(`Device session name: ${response.name}`);
    console.log(`Device session state: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetDeviceSession request failed for session ${deviceSessionId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END devicestreaming_v1_directaccessservice_devicesession_get]

module.exports = { getDeviceSession };