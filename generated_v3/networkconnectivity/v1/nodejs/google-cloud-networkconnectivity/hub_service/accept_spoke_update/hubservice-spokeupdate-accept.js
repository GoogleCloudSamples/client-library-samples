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

// [START networkconnectivity_v1_hubservice_accept_spoke_update]
'use strict';

const {HubServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new HubServiceClient();

/**
 * Accepts a pending update proposal for a Network Connectivity Center spoke in a hub.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the Network Connectivity Center hub.
 * @param {string} hubId - The identifier of the Network Connectivity Center hub.
 * @param {string} spokeUri - The URI or full resource name of the spoke with a pending update.
 * @param {string} spokeEtag - The current etag of the spoke with the pending update.
 */
async function acceptSpokeUpdate(projectId, hubId, spokeUri, spokeEtag) {
  try {
    const name = `projects/${projectId}/locations/global/hubs/${hubId}`;

    const request = {
      name,
      spokeUri,
      spokeEtag,
    };

    // Initiate long-running operation to accept spoke update
    const [operation] = await client.acceptSpokeUpdate(request);
    const [response] = await operation.promise();

    const spoke = response.spoke || {};
    console.log(`Spoke Name: ${spoke.name}`);
    console.log(`Create Time: ${spoke.createTime ? spoke.createTime.seconds : ''}`);
    console.log(`Etag: ${spoke.etag}`);
    console.log(`State: ${spoke.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId} hub=${hubId} spoke=${spokeUri}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed for project=${projectId} hub=${hubId} spoke=${spokeUri}: ${err.message}`);
    } else {
      console.error(`error: acceptSpokeUpdate failed for project=${projectId} hub=${hubId} spoke=${spokeUri}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { acceptSpokeUpdate };
// [END networkconnectivity_v1_hubservice_accept_spoke_update]