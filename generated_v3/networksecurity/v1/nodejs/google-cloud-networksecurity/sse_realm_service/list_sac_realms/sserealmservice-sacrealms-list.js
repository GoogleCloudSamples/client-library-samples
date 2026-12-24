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

// [START networksecurity_v1_sserealmservice_sacrealms_list]

const {SSERealmServiceClient} = require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new SSERealmServiceClient();

/**
 * Lists SAC realms in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID. SAC realms enforce 'global'.
 */
async function listSacRealms(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [response] = typeof client.listSacRealms === 'function'
      ? await client.listSacRealms(request)
      : await client.listSACRealms(request);

    const realms = Array.isArray(response)
      ? response
      : (response?.sacRealms || response?.sac_realms || []);

    for (const realm of realms) {
      console.log(`SAC Realm: ${realm.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the project ID and location ID are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListSacRealms request failed for project ${projectId} in location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_sserealmservice_sacrealms_list]

module.exports = { listSacRealms };