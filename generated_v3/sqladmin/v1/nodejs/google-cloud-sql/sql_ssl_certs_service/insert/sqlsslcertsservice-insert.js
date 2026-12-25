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

// [START sqladmin_v1_sqlsslcertsservice_insert]
'use strict';

const {SqlSslCertsServiceClient} = require('@google-cloud/sql');

const client = new SqlSslCertsServiceClient({fallback: true});

/**
 * Creates an SSL certificate for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID that contains the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID, excluding the project ID.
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

    // Creates an SSL certificate for the Cloud SQL instance
    const [response] = await client.insert(request);
    console.log(`Operation name: ${response.operation?.name}`);
    if (response.clientCert?.certInfo?.sha1Fingerprint) {
      console.log(`Certificate SHA-1 fingerprint: ${response.clientCert.certInfo.sha1Fingerprint}`);
    }
  } catch (err) {
    console.error(
      `error: failed to insert SSL certificate for project=${projectId}, instance=${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { insert };
// [END sqladmin_v1_sqlsslcertsservice_insert]