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

// [START alloydb_v1alpha_alloydbadmin_generate_client_certificate]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;

const client = new AlloyDBAdminClient();

/**
 * Generates an AlloyDB client certificate.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The identifier of the AlloyDB cluster (for example, 'example-cluster').
 * @param {string} publicKey - The PEM-encoded public key from the client to be signed by the Cluster CA.
 */
async function generateClientCertificate(projectId, locationId, clusterId, publicKey) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    const request = {
      parent,
      publicKey,
    };

    const [response] = await client.generateClientCertificate(request);
    console.log('Client certificate generated successfully.');
    if (response.caCert) {
      console.log(`CA certificate received: ${Boolean(response.caCert)}`);
    }
    if (response.pemCertificateChain && response.pemCertificateChain.length > 0) {
      console.log(`Certificate chain length: ${response.pemCertificateChain.length}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to generate client certificate for project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { generateClientCertificate };
// [END alloydb_v1alpha_alloydbadmin_generate_client_certificate]