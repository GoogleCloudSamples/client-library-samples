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

// [START networksecurity_v1_securityprofilegroupservice_securityprofile_get]

const {SecurityProfileGroupServiceClient} =
  require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new SecurityProfileGroupServiceClient();

/**
 * Retrieves a security profile.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the security profile (for example, 'global').
 * @param {string} securityProfileId - The identifier of the security profile.
 */
async function getSecurityProfile(projectId, locationId, securityProfileId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/securityProfiles/${securityProfileId}`;

    const [securityProfile] = await client.getSecurityProfile({name});

    console.log(`Retrieved security profile: ${securityProfile.name}`);
    return securityProfile;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetSecurityProfile request failed for security profile ${securityProfileId} in location ${locationId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_securityprofilegroupservice_securityprofile_get]

module.exports = {getSecurityProfile};