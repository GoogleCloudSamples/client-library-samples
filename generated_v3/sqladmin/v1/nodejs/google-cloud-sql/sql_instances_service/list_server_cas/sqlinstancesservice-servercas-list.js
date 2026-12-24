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

// [START sqladmin_v1_sqlinstancesservice_servercas_list]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Lists all trusted server Certificate Authorities (CAs) for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID (for example, 'example-instance').
 */
async function listServerCas(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.listServerCas(request);

    console.log(`Active CA version: ${response.activeVersion}`);
    if (response.certs) {
      for (const cert of response.certs) {
        const expirationTime =
          cert.expirationTime && cert.expirationTime.seconds
            ? new Date(Number(cert.expirationTime.seconds) * 1000).toISOString()
            : cert.expirationTime;
        console.log(`Certificate Common Name: ${cert.commonName}`);
        console.log(`Expiration Time: ${expirationTime}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND || err.code === 404) {
      console.error(`error: Cloud SQL instance ${instanceId} not found in project ${projectId}.`);
    } else if (err.code === status.PERMISSION_DENIED || err.code === 403) {
      console.error(`error: Permission denied accessing Cloud SQL instance ${instanceId} in project ${projectId}.`);
    } else {
      console.error(`error: RPC failed for instance ${instanceId} in project ${projectId} with status ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listServerCas };
// [END sqladmin_v1_sqlinstancesservice_servercas_list]