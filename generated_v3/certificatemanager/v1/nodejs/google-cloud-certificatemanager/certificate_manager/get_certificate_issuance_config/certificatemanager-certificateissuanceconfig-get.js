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

// [START certificatemanager_v1_certificatemanager_certificateissuanceconfig_get]
'use strict';

const {CertificateManagerClient} = require('@google-cloud/certificate-manager');

const client = new CertificateManagerClient();

/**
 * Retrieves an existing CertificateIssuanceConfig resource.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'global')
 * @param {string} certificateIssuanceConfigId - The identifier of the CertificateIssuanceConfig (for example, 'example-issuance-config')
 */
async function getCertificateIssuanceConfig(projectId, locationId, certificateIssuanceConfigId) {
  try {
    const name = client.certificateIssuanceConfigPath(
      projectId,
      locationId,
      certificateIssuanceConfigId
    );

    const request = {
      name,
    };

    const [certificateIssuanceConfig] =
      await client.getCertificateIssuanceConfig(request);

    console.log(`Certificate issuance config: ${certificateIssuanceConfig.name}`);
    if (certificateIssuanceConfig.createTime?.seconds) {
      const createDate = new Date(Number(certificateIssuanceConfig.createTime.seconds) * 1000).toISOString();
      console.log(`Creation date: ${createDate}`);
    }
    console.log(`CA pool: ${certificateIssuanceConfig.certificateAuthorityConfig?.certificateAuthorityServiceConfig?.caPool}`);
    console.log(`Key algorithm: ${certificateIssuanceConfig.keyAlgorithm}`);
    console.log(`Lifetime: ${certificateIssuanceConfig.lifetime?.seconds} seconds`);
    console.log(`Rotation window percentage: ${certificateIssuanceConfig.rotationWindowPercentage}%`);
  } catch (err) {
    console.error(
      `error: failed to retrieve certificate issuance config (projectId=${projectId}, locationId=${locationId}, certificateIssuanceConfigId=${certificateIssuanceConfigId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getCertificateIssuanceConfig };
// [END certificatemanager_v1_certificatemanager_certificateissuanceconfig_get]