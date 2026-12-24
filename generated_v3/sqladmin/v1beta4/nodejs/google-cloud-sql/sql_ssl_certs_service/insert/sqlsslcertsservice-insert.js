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

// [START sqladmin_v1beta4_sqlsslcertsservice_insert]
'use strict';

const {SqlSslCertsServiceClient} = require('@google-cloud/sql').v1beta4;
const {status} = require('@grpc/grpc-js');

const client = new SqlSslCertsServiceClient({fallback: true});

/**
 * Creates an SSL certificate for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID.
 */
async function insert(projectId, instanceId) {
  try {
    const body = {
      commonName: 'example-client-cert',
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [response] = await client.insert(request);

    if (response.operation?.name) {
      console.log(`SSL certificate insert operation name: ${response.operation.name}`);
    }
    if (response.clientCert?.certInfo) {
      const certInfo = response.clientCert.certInfo;
      console.log(`Common name: ${certInfo.commonName}`);
      if (certInfo.sha1Fingerprint) {
        console.log(`SHA-1 fingerprint: ${certInfo.sha1Fingerprint}`);
      }
      if (certInfo.expirationTime) {
        const exp = certInfo.expirationTime.seconds
          ? new Date(Number(certInfo.expirationTime.seconds) * 1000).toISOString()
          : certInfo.expirationTime;
        console.log(`Expiration date: ${exp}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Cloud SQL instance or project not found: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`Certificate already exists: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`API error: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { insert };
// [END sqladmin_v1beta4_sqlsslcertsservice_insert]