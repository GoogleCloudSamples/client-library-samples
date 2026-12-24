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

// [START sqladmin_v1_sqlsslcertsservice_list]
'use strict';

const {SqlSslCertsServiceClient} = require('@google-cloud/sql');

const client = new SqlSslCertsServiceClient({fallback: true});

function formatTimestamp(ts) {
  if (!ts) {
    return 'N/A';
  }
  if (typeof ts === 'string') {
    return ts;
  }
  if (ts.seconds !== undefined && ts.seconds !== null) {
    return new Date(Number(ts.seconds) * 1000).toISOString();
  }
  return 'N/A';
}

/**
 * Lists SSL certificates for a Cloud SQL instance.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} instanceId - Cloud SQL instance ID.
 */
async function list(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.list(request);
    const certificates = response.items || [];

    for (const cert of certificates) {
      console.log(`Common Name: ${cert.commonName || 'N/A'}`);
      console.log(`Creation Time: ${formatTimestamp(cert.createTime)}`);
      console.log(`Expiration Time: ${formatTimestamp(cert.expirationTime)}`);
      console.log(`SHA1 Fingerprint: ${cert.sha1Fingerprint || 'N/A'}`);
      console.log(`Serial Number: ${cert.certSerialNumber || 'N/A'}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list SSL certificates for project ${projectId}, instance ${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1_sqlsslcertsservice_list]