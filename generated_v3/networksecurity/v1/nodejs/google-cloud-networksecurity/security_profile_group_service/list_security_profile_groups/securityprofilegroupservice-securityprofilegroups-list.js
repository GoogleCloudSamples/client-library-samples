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

// [START networksecurity_v1_securityprofilegroupservice_securityprofilegroups_list]

const {SecurityProfileGroupServiceClient} =
  require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new SecurityProfileGroupServiceClient();

/**
 * Lists security profile groups in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 */
async function listSecurityProfileGroups(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const [securityProfileGroups] = await client.listSecurityProfileGroups({
      parent,
    });

    for (const group of securityProfileGroups) {
      console.log(`Security profile group: ${group.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Ensure the project and location exist and are correctly specified: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Ensure the credentials have necessary access to the resource: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListSecurityProfileGroups request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_securityprofilegroupservice_securityprofilegroups_list]

module.exports = { listSecurityProfileGroups };