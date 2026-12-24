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

// [START sqladmin_v1beta4_sqlsslcertsservice_get]
'use strict';

const {SqlSslCertsServiceClient} = require('@google-cloud/sql');

const client = new SqlSslCertsServiceClient({fallback: true});

/**
 * Retrieves an SSL certificate for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID that contains the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID. This does not include the project ID.
 * @param {string} sslCertId - The SHA-1 fingerprint of the SSL certificate to retrieve.
 */
async function get(projectId, instanceId, sslCertId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      sha1Fingerprint: sslCertId,
    };

    const [response] = await client.get(request);

    console.log(`Resource ID: ${response.sha1Fingerprint}`);
    console.log(`Display Name: ${response.commonName}`);
    if (response.createTime) {
      console.log(`Creation Date: ${response.createTime.seconds || response.createTime}`);
    }
    console.log(`Expiration Time: ${response.expirationTime ? (response.expirationTime.seconds || response.expirationTime) : ''}`);
    console.log(`Instance: ${response.instance}`);
  } catch (err) {
    console.error(
      `error: Failed to retrieve SSL certificate (project=${projectId}, instance=${instanceId}, sha1Fingerprint=${sslCertId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {get};
// [END sqladmin_v1beta4_sqlsslcertsservice_get]