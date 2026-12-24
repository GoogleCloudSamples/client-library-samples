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

// [START networksecurity_v1_mirroring_mirroringendpointgroups_list]

const {MirroringClient} = require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new MirroringClient();

/**
 * Lists mirroring endpoint groups in a specified location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The cloud location (for example, 'global').
 */
async function listMirroringEndpointGroups(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
    };

    const [endpointGroups] = await client.listMirroringEndpointGroups(request);

    for (const endpointGroup of endpointGroups) {
      console.log(`Endpoint Group: ${endpointGroup.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that the credentials have required access permissions: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListMirroringEndpointGroups request failed in location ${locationId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_mirroring_mirroringendpointgroups_list]

module.exports = { listMirroringEndpointGroups };