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

// [START memorystore_v1beta_memorystore_certificateauthority_get]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');

const client = new MemorystoreClient({fallback: true});

/**
 * Retrieves the certificate authority for a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - ID of the Instance (for example, 'example-instance-id')
 */
async function getCertificateAuthority(projectId, locationId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

    const request = {
      name,
    };

    const [certificateAuthority] = await client.getCertificateAuthority(request);
    const caCertChains = certificateAuthority.managedServerCa?.caCerts?.length || 0;
    console.log(`Certificate Authority Name: ${certificateAuthority.name}`);
    console.log(`CA Certificate Chains: ${caCertChains}`);
  } catch (err) {
    console.error(
      `error: failed to retrieve certificate authority for project=${projectId}, location=${locationId}, instance=${instanceId}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { getCertificateAuthority };
// [END memorystore_v1beta_memorystore_certificateauthority_get]