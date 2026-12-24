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

// [START sqladmin_v1beta4_sqlsslcertsservice_list]
'use strict';

const {SqlSslCertsServiceClient} = require('@google-cloud/sql');

const client = new SqlSslCertsServiceClient({fallback: true});

/**
 * Lists all SSL certificates for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID.
 */
async function list(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.list(request);
    const certs = response.items || [];

    if (certs.length === 0) {
      console.log('No SSL certificates found for the instance.');
      return;
    }

    for (const cert of certs) {
      const createTime = cert.createTime?.seconds
        ? new Date(Number(cert.createTime.seconds) * 1000).toISOString()
        : 'N/A';
      const expirationTime = cert.expirationTime?.seconds
        ? new Date(Number(cert.expirationTime.seconds) * 1000).toISOString()
        : 'N/A';

      console.log(`Resource ID: ${cert.sha1Fingerprint ?? 'N/A'}`);
      console.log(`  Common Name: ${cert.commonName ?? 'N/A'}`);
      console.log(`  Creation Date: ${createTime}`);
      console.log(`  Expiration Time: ${expirationTime}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list SSL certificates for project=${projectId}, instance=${instanceId}: ${err.message}`,
    );
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1beta4_sqlsslcertsservice_list]