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

// [START apihub_v1_apihubcurate_curations_list]

const {ApiHubCurateClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubCurateClient();

/**
 * Use the listCurations method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 */
async function listCurations(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [curations] = await client.listCurations(request);

    for (const curation of curations) {
      console.log(`Curation name: ${curation.name}`);
      console.log(`Display name: ${curation.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the specified project and location exist: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the principal has the necessary IAM permissions to list curations: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListCurations request failed for project ${projectId} in location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END apihub_v1_apihubcurate_curations_list]

module.exports = { listCurations };