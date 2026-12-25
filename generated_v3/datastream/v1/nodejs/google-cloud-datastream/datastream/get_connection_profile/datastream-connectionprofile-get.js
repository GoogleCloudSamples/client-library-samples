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

// [START datastream_v1_datastream_connectionprofile_get]

const {DatastreamClient} = require('@google-cloud/datastream');
const {status} = require('@grpc/grpc-js');

const client = new DatastreamClient();

/**
 * Gets details of a connection profile in Datastream.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the connection profile is located (for example, us-central1).
 * @param {string} connectionProfileId - The connection profile identifier.
 */
async function getConnectionProfile(projectId, locationId, connectionProfileId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/connectionProfiles/${connectionProfileId}`;

    const [connectionProfile] = await client.getConnectionProfile({name});

    console.log(`Connection profile: ${connectionProfile.name}`);
    console.log(`Display name: ${connectionProfile.displayName}`);
    console.log(`State: ${connectionProfile.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetConnectionProfile request failed for profile ${connectionProfileId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END datastream_v1_datastream_connectionprofile_get]

module.exports = { getConnectionProfile };