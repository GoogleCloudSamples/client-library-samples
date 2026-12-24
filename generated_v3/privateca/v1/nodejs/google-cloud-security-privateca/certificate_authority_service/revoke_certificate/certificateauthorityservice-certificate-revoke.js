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

// [START privateca_v1_certificateauthorityservice_revoke_certificate]

const {CertificateAuthorityServiceClient} = require('@google-cloud/security-private-ca');
const {status} = require('@grpc/grpc-js');

const client = new CertificateAuthorityServiceClient();

/**
 * Use the revokeCertificate method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the CA pool and certificate are located.
 * @param {string} caPoolId - The ID of the CA pool.
 * @param {string} certificateId - The ID of the certificate to revoke.
 */
async function revokeCertificate(projectId, locationId, caPoolId, certificateId) {
  try {
    const reason = 'KEY_COMPROMISE';
    const name = `projects/${projectId}/locations/${locationId}/caPools/${caPoolId}/certificates/${certificateId}`;

    const [certificate] = await client.revokeCertificate({
      name,
      reason,
    });

    console.log(`Revoked certificate: ${certificate.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: RevokeCertificate failed for certificate ${certificateId} in CA pool ${caPoolId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END privateca_v1_certificateauthorityservice_revoke_certificate]

module.exports = { revokeCertificate };