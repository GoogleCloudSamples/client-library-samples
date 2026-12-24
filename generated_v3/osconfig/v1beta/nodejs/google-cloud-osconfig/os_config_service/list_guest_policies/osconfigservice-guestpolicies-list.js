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

// [START osconfig_v1beta_osconfigservice_guestpolicies_list]

const {v1beta} = require('@google-cloud/os-config');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.OsConfigServiceClient();

/**
 * Lists OS Config guest policies in a project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listGuestPolicies(projectId) {
  try {
    const parent = `projects/${projectId}`;
    const request = {
      parent,
    };

    const [guestPolicies] = await client.listGuestPolicies(request);
    for (const policy of guestPolicies) {
      console.log(`Guest policy: ${policy.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the required access permissions are granted: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListGuestPolicies request failed for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END osconfig_v1beta_osconfigservice_guestpolicies_list]

module.exports = {listGuestPolicies};