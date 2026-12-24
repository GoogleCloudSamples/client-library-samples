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

// [START privilegedaccessmanager_v1_privilegedaccessmanager_grants_search]

const {PrivilegedAccessManagerClient} = require('@google-cloud/privilegedaccessmanager');
const {status} = require('@grpc/grpc-js');

const client = new PrivilegedAccessManagerClient();

/**
 * Searches grants under an entitlement.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID (for example, 'global' or a supported region).
 * @param {string} entitlementId - The ID of the existing entitlement under which to search grants.
 */
async function searchGrants(projectId, locationId, entitlementId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/entitlements/${entitlementId}`;
    const callerRelationship = 'HAD_CREATED';

    const request = {
      parent,
      callerRelationship,
    };

    const [grants] = await client.searchGrants(request);

    if (!grants || grants.length === 0) {
      console.log('No grants found.');
      return;
    }

    for (const grant of grants) {
      console.log(`Grant: ${grant.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the entitlement exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: SearchGrants request failed for entitlement ${entitlementId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END privilegedaccessmanager_v1_privilegedaccessmanager_grants_search]

module.exports = { searchGrants };