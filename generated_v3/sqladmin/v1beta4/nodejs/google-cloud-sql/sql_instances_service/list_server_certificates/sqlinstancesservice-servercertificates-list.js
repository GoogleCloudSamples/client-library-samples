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

// [START sqladmin_v1beta4_sqlinstancesservice_servercertificates_list]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql').v1beta4;
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Lists server certificates for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} instanceId - The Cloud SQL instance ID, excluding the project ID (for example, 'example-instance').
 */
async function listServerCertificates(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.listServerCertificates(request);

    console.log(`Active certificate version: ${response.activeVersion}`);
    if (response.serverCerts) {
      for (const cert of response.serverCerts) {
        const expiration = cert.expirationTime?.seconds
          ? new Date(Number(cert.expirationTime.seconds) * 1000).toISOString()
          : cert.expirationTime;
        console.log(
          `Server certificate: ${cert.commonName}, expiration: ${expiration}`
        );
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: instance ${instanceId} not found in project ${projectId}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing instance ${instanceId} in project ${projectId}`);
    } else {
      console.error(`error: failed to list server certificates for instance ${instanceId} in project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listServerCertificates };
// [END sqladmin_v1beta4_sqlinstancesservice_servercertificates_list]