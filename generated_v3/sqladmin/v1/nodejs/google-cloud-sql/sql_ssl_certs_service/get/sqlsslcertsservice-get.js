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

// [START sqladmin_v1_sqlsslcertsservice_get]
'use strict';

const {SqlSslCertsServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlSslCertsServiceClient({fallback: true});

/**
 * Retrieves an SSL certificate for a Cloud SQL instance.
 *
 * @param {string} projectId - Project ID of the project that contains the Cloud SQL instance.
 * @param {string} instanceId - Cloud SQL instance ID. This does not include the project ID.
 * @param {string} sslCertId - The SHA-1 fingerprint identifying the SSL certificate.
 */
async function get(projectId, instanceId, sslCertId) {
  const request = {
    project: projectId,
    instance: instanceId,
    sha1Fingerprint: sslCertId,
  };

  try {
    const [response] = await client.get(request);
    console.log(`SSL certificate retrieved for instance: ${instanceId}`);
    console.log(`Common name: ${response.commonName}`);
    console.log(`SHA-1 fingerprint: ${response.sha1Fingerprint}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`SSL certificate not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied retrieving SSL certificate: ${err.message}`);
    } else {
      console.error(`Failed to retrieve SSL certificate: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { get };
// [END sqladmin_v1_sqlsslcertsservice_get]