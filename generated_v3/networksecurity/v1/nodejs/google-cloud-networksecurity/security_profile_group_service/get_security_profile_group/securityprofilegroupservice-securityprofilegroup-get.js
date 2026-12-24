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

// [START networksecurity_v1_securityprofilegroupservice_securityprofilegroup_get]

const {SecurityProfileGroupServiceClient} =
  require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new SecurityProfileGroupServiceClient();

/**
 * Retrieves a security profile group.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the security profile group is located (for example, 'global' or 'us-central1').
 * @param {string} securityProfileGroupId - The ID of the security profile group to retrieve (for example, 'security-profile-group-1').
 */
async function getSecurityProfileGroup(projectId, locationId, securityProfileGroupId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/securityProfileGroups/${securityProfileGroupId}`;
    const [securityProfileGroup] = await client.getSecurityProfileGroup({name});
    console.log(`Security profile group: ${securityProfileGroup.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: getSecurityProfileGroup failed for security profile group ${securityProfileGroupId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_securityprofilegroupservice_securityprofilegroup_get]

module.exports = { getSecurityProfileGroup };