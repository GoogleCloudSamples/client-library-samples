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

// [START netapp_v1_netapp_hostgroup_update]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Updates the description of an existing NetApp host group.
 *
 * @param {string} locationId - The Google Cloud location (region) where the host group is located (for example, 'us-central1').
 * @param {string} hostGroupId - The ID of the existing host group to update.
 * @param {string} projectId - The ID of the Google Cloud project.
 */
async function updateHostGroup(locationId, hostGroupId, projectId) {
  try {
    const hostGroup = {
      name: `projects/${projectId}/locations/${locationId}/hostGroups/${hostGroupId}`,
      description: 'Updated host group description for production workloads.',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      hostGroup,
      updateMask,
    };

    // UpdateHostGroup returns a long-running operation.
    const [operation] = await client.updateHostGroup(request);
    const [response] = await operation.promise();

    console.log(`Updated host group: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Host group not found (project=${projectId}, location=${locationId}, hostGroup=${hostGroupId}): ${err.message}`);
    } else if (err.code && Object.values(status).includes(err.code)) {
      console.error(`error: Google Cloud API error [code ${err.code}] (project=${projectId}, location=${locationId}, hostGroup=${hostGroupId}): ${err.details || err.message}`);
    } else {
      console.error(`error: Unexpected error updating host group (project=${projectId}, location=${locationId}, hostGroup=${hostGroupId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { updateHostGroup };
// [END netapp_v1_netapp_hostgroup_update]