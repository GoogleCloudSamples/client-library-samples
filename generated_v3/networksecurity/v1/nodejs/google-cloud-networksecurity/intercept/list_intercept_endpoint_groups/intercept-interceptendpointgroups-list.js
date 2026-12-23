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

// [START networksecurity_v1_intercept_interceptendpointgroups_list]

const {InterceptClient} = require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new InterceptClient();

/**
 * Lists intercept endpoint groups in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location where the intercept endpoint groups reside, typically 'global'.
 */
async function listInterceptEndpointGroups(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [endpointGroups] = await client.listInterceptEndpointGroups({
      parent,
    });

    for (const endpointGroup of endpointGroups) {
      console.log(`Endpoint group: ${endpointGroup.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the location is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListInterceptEndpointGroups request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_intercept_interceptendpointgroups_list]

module.exports = { listInterceptEndpointGroups };