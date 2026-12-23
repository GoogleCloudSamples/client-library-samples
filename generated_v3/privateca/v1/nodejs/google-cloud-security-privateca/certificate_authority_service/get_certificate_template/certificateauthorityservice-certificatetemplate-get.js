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

// [START privateca_v1_certificateauthorityservice_certificatetemplate_get]

const {CertificateAuthorityServiceClient} = require('@google-cloud/security-private-ca');
const {status} = require('@grpc/grpc-js');

const client = new CertificateAuthorityServiceClient();

/**
 * Retrieves a certificate template.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the certificate template.
 * @param {string} certificateTemplateId - The identifier of the CertificateTemplate to retrieve, matching regex `[a-zA-Z0-9_-]{1,63}`.
 */
async function getCertificateTemplate(projectId, locationId, certificateTemplateId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/certificateTemplates/${certificateTemplateId}`;

    const request = {
      name,
    };

    const [certificateTemplate] = await client.getCertificateTemplate(request);
    console.log(`Certificate template: ${certificateTemplate.name}`);
    return certificateTemplate;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the certificate template exists and that the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetCertificateTemplate request failed for certificate template ${certificateTemplateId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END privateca_v1_certificateauthorityservice_certificatetemplate_get]

module.exports = { getCertificateTemplate };