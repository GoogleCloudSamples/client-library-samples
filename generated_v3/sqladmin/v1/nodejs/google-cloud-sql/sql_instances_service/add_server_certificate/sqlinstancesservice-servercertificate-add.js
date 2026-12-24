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

// [START sqladmin_v1_sqlinstancesservice_add_server_certificate]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});
const addServerCertificateRule = client._protos
  .lookupService('google.cloud.sql.v1.SqlInstancesService')
  .methods.AddServerCertificate.parsedOptions.find(
    opt => opt['(google.api.http)']
  );
if (addServerCertificateRule) {
  addServerCertificateRule['(google.api.http)'].body = '*';
}

/**
 * Adds a new trusted server certificate version for a Cloud SQL instance using Certificate Authority Service (CAS).
 *
 * @param {string} projectId - The ID of the Google Cloud project containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID (excluding the project ID).
 */
async function addServerCertificate(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    // Submits a request to add a server certificate for a CAS-configured instance
    const [operation] = await client.addServerCertificate(request);
    console.log(`Operation name: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: instance or project not found (project=${projectId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed (project=${projectId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: API request failed with code ${err.code} (project=${projectId}, instance=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { addServerCertificate };
// [END sqladmin_v1_sqlinstancesservice_add_server_certificate]