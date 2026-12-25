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

// [START sqladmin_v1_sqlinstancesservice_entraidcertificates_list]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Lists Microsoft Entra ID certificates for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID, excluding the project ID (for example, 'example-instance').
 */
async function listEntraIdCertificates(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.listEntraIdCertificates(request);

    if (!response.certs || response.certs.length === 0) {
      console.log('No Microsoft Entra ID certificates found.');
      return;
    }

    console.log('Microsoft Entra ID certificates:');
    for (const cert of response.certs) {
      console.log(`- Common Name: ${cert.commonName}`);
      console.log(`  Expiration Time: ${cert.expirationTime?.seconds ? new Date(Number(cert.expirationTime.seconds) * 1000).toISOString() : cert.expirationTime}`);
    }
  } catch (err) {
    console.error(`error: Failed to list Entra ID certificates for instance ${instanceId} in project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { listEntraIdCertificates };
// [END sqladmin_v1_sqlinstancesservice_entraidcertificates_list]