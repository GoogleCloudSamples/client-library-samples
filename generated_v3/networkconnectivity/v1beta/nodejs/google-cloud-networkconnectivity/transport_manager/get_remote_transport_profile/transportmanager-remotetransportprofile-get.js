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

// [START networkconnectivity_v1beta_transportmanager_remotetransportprofile_get]

const {TransportManagerClient} = require('@google-cloud/network-connectivity').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new TransportManagerClient();

/**
 * Retrieves details for an existing remote transport profile.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the remote transport profile.
 * @param {string} remoteTransportProfileId - The ID of the remote transport profile, typically formatted as provider-site.
 */
async function getRemoteTransportProfile(projectId, locationId, remoteTransportProfileId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/remoteTransportProfiles/${remoteTransportProfileId}`;
    const [response] = await client.getRemoteTransportProfile({name});

    console.log(`Retrieved remote transport profile: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: GetRemoteTransportProfile request failed for remote transport profile ${remoteTransportProfileId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkconnectivity_v1beta_transportmanager_remotetransportprofile_get]

module.exports = { getRemoteTransportProfile };