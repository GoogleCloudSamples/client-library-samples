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

// [START privateca_v1_certificateauthorityservice_certificate_get]

const {CertificateAuthorityServiceClient} = require('@google-cloud/security-private-ca');
const {status} = require('@grpc/grpc-js');

const client = new CertificateAuthorityServiceClient();

/**
 * Use the getCertificate method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region.
 * @param {string} caPoolId - The ID of the CA pool containing the certificate.
 * @param {string} certificateId - The ID of the Certificate to get.
 */
async function getCertificate(projectId, locationId, caPoolId, certificateId) {
  try {
    // Construct the fully-qualified certificate resource name.
    const name = client.certificatePath(
      projectId,
      locationId,
      caPoolId,
      certificateId
    );

    const [certificate] = await client.getCertificate({name});

    console.log(`Certificate name: ${certificate.name}`);
    console.log(`Create time: ${certificate.createTime?.seconds}`);
    return certificate;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the certificate exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetCertificate request failed for certificate ${certificateId} in CA pool ${caPoolId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END privateca_v1_certificateauthorityservice_certificate_get]

module.exports = { getCertificate };