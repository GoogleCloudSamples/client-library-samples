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

// [START networksecurity_v1_securityprofilegroupservice_securityprofilegroup_update]

const {SecurityProfileGroupServiceClient} = require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new SecurityProfileGroupServiceClient();

/**
 * Updates a security profile group.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location for the security profile group, such as 'global'.
 * @param {string} securityProfileGroupId - The identifier of the security profile group to update.
 */
async function updateSecurityProfileGroup(projectId, locationId, securityProfileGroupId) {
  try {
    const securityProfileGroup = {
      name: `projects/${projectId}/locations/${locationId}/securityProfileGroups/${securityProfileGroupId}`,
      description: 'Updated security profile group description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      securityProfileGroup,
      updateMask,
    };

    const [operation] = await client.updateSecurityProfileGroup(request);
    const [response] = await operation.promise();

    console.log(`Updated security profile group: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: UpdateSecurityProfileGroup request failed for security profile group ${securityProfileGroupId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_securityprofilegroupservice_securityprofilegroup_update]

module.exports = { updateSecurityProfileGroup };