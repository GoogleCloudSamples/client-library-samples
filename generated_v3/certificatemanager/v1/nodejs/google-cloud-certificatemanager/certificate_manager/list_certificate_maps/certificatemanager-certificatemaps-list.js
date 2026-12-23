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

// [START certificatemanager_v1_certificatemanager_certificatemaps_list]

const {CertificateManagerClient} = require('@google-cloud/certificate-manager');
const {status} = require('@grpc/grpc-js');

const client = new CertificateManagerClient();

/**
 * Lists certificate maps in a given Google Cloud project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or 'global' location.
 */
async function listCertificateMaps(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [certificateMaps] = await client.listCertificateMaps({parent});

    for (const certificateMap of certificateMaps) {
      console.log(`Certificate Map: ${certificateMap.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the parent project and location exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListCertificateMaps request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END certificatemanager_v1_certificatemanager_certificatemaps_list]

module.exports = { listCertificateMaps };