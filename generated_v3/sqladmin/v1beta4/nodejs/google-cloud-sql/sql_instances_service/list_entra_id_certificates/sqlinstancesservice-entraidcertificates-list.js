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

// [START sqladmin_v1beta4_sqlinstancesservice_entraidcertificates_list]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql').v1beta4;
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: 'rest'});

/**
 * Use the listEntraIdCertificates method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} instanceId - The Cloud SQL instance ID (for example, 'example-instance'). Does not include the project ID.
 */
async function listEntraIdCertificates(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.listEntraIdCertificates(request);
    console.log(`Retrieved Microsoft Entra ID certificates for instance: ${instanceId}`);

    if (response.certs && response.certs.length > 0) {
      for (const certificate of response.certs) {
        console.log(`Certificate Common Name: ${certificate.commonName || 'N/A'}`);
        const expiration = certificate.expirationTime && certificate.expirationTime.seconds
          ? new Date(Number(certificate.expirationTime.seconds) * 1000).toISOString()
          : (certificate.expirationTime || 'N/A');
        console.log(`Expiration Date: ${expiration}`);
      }
    } else {
      console.log('No Microsoft Entra ID certificates found.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance ${instanceId} was not found in project ${projectId}.`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while accessing instance ${instanceId} in project ${projectId}.`);
    } else {
      console.error(`error: Failed to list Microsoft Entra ID certificates for instance ${instanceId} in project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listEntraIdCertificates };
// [END sqladmin_v1beta4_sqlinstancesservice_entraidcertificates_list]