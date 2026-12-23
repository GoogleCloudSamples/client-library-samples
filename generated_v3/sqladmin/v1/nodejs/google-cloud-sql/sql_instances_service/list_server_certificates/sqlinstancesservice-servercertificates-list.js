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

// [START sqladmin_v1_sqlinstancesservice_servercertificates_list]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Lists all versions of server certificates for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID.
 */
async function listServerCertificates(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.listServerCertificates(request);
    console.log(`Active Version: ${response.activeVersion || 'N/A'}`);

    const certificates = response.serverCerts || [];
    for (const cert of certificates) {
      const createTime = cert.createTime?.seconds
        ? new Date(Number(cert.createTime.seconds) * 1000).toISOString()
        : cert.createTime || 'N/A';
      const expirationTime = cert.expirationTime?.seconds
        ? new Date(Number(cert.expirationTime.seconds) * 1000).toISOString()
        : cert.expirationTime || 'N/A';
      console.log(`Certificate Serial Number: ${cert.certSerialNumber || 'N/A'}`);
      console.log(`Common Name: ${cert.commonName || 'N/A'}`);
      console.log(`Creation Time: ${createTime}`);
      console.log(`Expiration Time: ${expirationTime}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to list server certificates for instance ${instanceId} in project ${projectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listServerCertificates };
// [END sqladmin_v1_sqlinstancesservice_servercertificates_list]