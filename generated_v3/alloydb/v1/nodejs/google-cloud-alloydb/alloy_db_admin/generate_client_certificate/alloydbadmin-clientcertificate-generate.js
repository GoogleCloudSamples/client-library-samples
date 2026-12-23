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

// [START alloydb_v1_alloydbadmin_generate_client_certificate]
'use strict';

const {generateKeyPairSync} = require('crypto');
const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Generates a client certificate signed by an AlloyDB cluster CA.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the AlloyDB cluster (for example, 'example-cluster').
 */
async function generateClientCertificate(projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const {publicKey} = generateKeyPairSync('rsa', {
      modulusLength: 2048,
      publicKeyEncoding: {
        type: 'spki',
        format: 'pem',
      },
      privateKeyEncoding: {
        type: 'pkcs8',
        format: 'pem',
      },
    });

    const request = {
      parent,
      publicKey,
    };

    const [response] = await client.generateClientCertificate(request);

    console.log(`CA certificate: ${response.caCert}`);
    console.log(`Certificate chain: ${(response.pemCertificateChain || []).join('\n')}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster not found for projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}: ${err.message}`);
    } else {
      console.error(`error: Failed to generate client certificate for projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { generateClientCertificate };
// [END alloydb_v1_alloydbadmin_generate_client_certificate]