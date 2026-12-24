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

// [START kmsinventory_v1_keytrackingservice_protectedresourcessummary_get]

const {KeyTrackingServiceClient} = require('@google-cloud/kms-inventory');
const {status} = require('@grpc/grpc-js');

const client = new KeyTrackingServiceClient();

/**
 * Retrieves the protected resources summary for a Cloud KMS crypto key.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the KMS resources, such as 'us-central1' or 'global'.
 * @param {string} keyRingId - The caller-chosen ID of the Cloud KMS key ring.
 * @param {string} cryptoKeyId - The caller-chosen ID of the Cloud KMS crypto key.
 */
async function getProtectedResourcesSummary(projectId, locationId, keyRingId, cryptoKeyId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/keyRings/${keyRingId}/cryptoKeys/${cryptoKeyId}`;
    const fallbackScope = 'FALLBACK_SCOPE_PROJECT';

    const request = {
      name,
      fallbackScope,
    };

    const [response] = await client.getProtectedResourcesSummary(request);

    console.log(`Protected resources summary: ${response.name}`);
    console.log(`Resource count: ${response.resourceCount}`);
    console.log(`Project count: ${response.projectCount}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetProtectedResourcesSummary request failed for crypto key ${cryptoKeyId} in key ring ${keyRingId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END kmsinventory_v1_keytrackingservice_protectedresourcessummary_get]

module.exports = { getProtectedResourcesSummary };