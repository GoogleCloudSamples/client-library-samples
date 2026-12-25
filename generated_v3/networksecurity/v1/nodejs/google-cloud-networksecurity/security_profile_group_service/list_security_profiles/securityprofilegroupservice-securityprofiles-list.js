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

// [START networksecurity_v1_securityprofilegroupservice_securityprofiles_list]

const {SecurityProfileGroupServiceClient} =
  require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new SecurityProfileGroupServiceClient();

/**
 * Use the listSecurityProfiles method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the security profiles are located (for example, 'global' or 'us-central1').
 */
async function listSecurityProfiles(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const [profiles] = await client.listSecurityProfiles({
      parent,
    });

    for (const profile of profiles) {
      console.log(`Security Profile: ${profile.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListSecurityProfiles request failed in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_securityprofilegroupservice_securityprofiles_list]

module.exports = { listSecurityProfiles };