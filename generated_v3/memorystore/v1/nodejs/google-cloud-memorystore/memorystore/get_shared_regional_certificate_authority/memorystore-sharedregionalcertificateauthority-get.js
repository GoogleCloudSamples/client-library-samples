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

// [START memorystore_v1_memorystore_sharedregionalcertificateauthority_get]

const {MemorystoreClient} = require('@google-cloud/memorystore');
const {status} = require('@grpc/grpc-js');

const client = new MemorystoreClient();

/**
 * Retrieves the shared regional certificate authority for Memorystore.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 */
async function getSharedRegionalCertificateAuthority(projectId, locationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/sharedRegionalCertificateAuthority`;
    const request = {
      name,
    };

    const [response] = await client.getSharedRegionalCertificateAuthority(request);
    console.log(`Certificate authority: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the region is supported: ${err.message}`
      );
    } else {
      console.error(
        `Error: Failed to retrieve shared regional certificate authority for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END memorystore_v1_memorystore_sharedregionalcertificateauthority_get]

module.exports = { getSharedRegionalCertificateAuthority };