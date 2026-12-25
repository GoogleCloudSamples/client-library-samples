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

// [START networkservices_v1_depservice_lbtrafficextensions_list]

const {DepServiceClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new DepServiceClient();

/**
 * Lists load balancing traffic extensions in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or 'global' where the resource is located (for example, 'us-central1' or 'global').
 */
async function listLbTrafficExtensions(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [extensions] = await client.listLbTrafficExtensions(request);
    for (const extension of extensions) {
      console.log(`LB traffic extension: ${extension.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListLbTrafficExtensions request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkservices_v1_depservice_lbtrafficextensions_list]

module.exports = { listLbTrafficExtensions };