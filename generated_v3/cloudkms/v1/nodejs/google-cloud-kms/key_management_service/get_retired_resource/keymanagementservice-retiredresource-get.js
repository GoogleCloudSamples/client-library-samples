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

// [START cloudkms_v1_keymanagementservice_retiredresource_get]

const {KeyManagementServiceClient} = require('@google-cloud/kms');
const {status} = require('@grpc/grpc-js');

const client = new KeyManagementServiceClient();

/**
 * Use the getRetiredResource method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (for example, 'global' or 'us-central1').
 * @param {string} retiredResourceId - The server-generated identifier of the retired resource to retrieve. Read this value from a deleted CryptoKey's operation metadata or a ListRetiredResources response.
 */
async function getRetiredResource(projectId, locationId, retiredResourceId) {
  try {
    // Construct the resource name for the retired resource
    const name = `projects/${projectId}/locations/${locationId}/retiredResources/${retiredResourceId}`;

    const [retiredResource] = await client.getRetiredResource({name});

    console.log(`Retrieved retired resource: ${retiredResource.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the retired resource exists and the identifier is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetRetiredResource request failed for retired resource ${retiredResourceId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END cloudkms_v1_keymanagementservice_retiredresource_get]

module.exports = { getRetiredResource };