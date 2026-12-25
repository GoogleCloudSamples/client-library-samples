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

// [START alloydb_v1beta_alloydbadmin_generate_client_certificate]
'use strict';

const crypto = require('node:crypto');
const {v1beta} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AlloyDBAdminClient();

/**
 * Generates an AlloyDB client certificate.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the existing AlloyDB cluster (for example, 'example-cluster-id').
 */
async function generateClientCertificate(projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const {publicKey} = crypto.generateKeyPairSync('rsa', {
      modulusLength: 2048,
      publicKeyEncoding: {type: 'spki', format: 'pem'},
      privateKeyEncoding: {type: 'pkcs8', format: 'pem'},
    });

    // Request client certificate generation with a one-hour validity duration
    const request = {
      parent,
      certDuration: {
        seconds: 3600,
      },
      publicKey,
    };

    const [response] = await client.generateClientCertificate(request);

    console.log('Client certificate generated successfully.');
    console.log(`CA Certificate:\n${response.caCert}`);
    console.log(
      `PEM Certificate Chain:\n${(response.pemCertificateChain || []).join('\n')}`
    );
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: cluster not found (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`
      );
    } else {
      console.error(
        `error: generateClientCertificate failed (project=${projectId}, location=${locationId}, cluster=${clusterId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { generateClientCertificate };
// [END alloydb_v1beta_alloydbadmin_generate_client_certificate]