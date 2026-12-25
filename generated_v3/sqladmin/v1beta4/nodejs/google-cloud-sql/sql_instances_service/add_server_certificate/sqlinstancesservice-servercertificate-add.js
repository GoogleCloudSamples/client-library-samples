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

// [START sqladmin_v1beta4_sqlinstancesservice_add_server_certificate]
'use strict';

const {v1beta4} = require('@google-cloud/sql');

const client = new v1beta4.SqlInstancesServiceClient({fallback: true});

// Work around google-gax REST transcoding sending '""' for bodyless POST RPCs.
const addServerCertMethod = client._protos
  .lookupService('google.cloud.sql.v1beta4.SqlInstancesService')
  .methods.AddServerCertificate;
if (addServerCertMethod?.parsedOptions?.[0]?.['(google.api.http)']) {
  addServerCertMethod.parsedOptions[0]['(google.api.http)'].body = '*';
}

/**
 * Adds a new trusted server certificate version for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID.
 */
async function addServerCertificate(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [operation] = await client.addServerCertificate(request);
    console.log(`Add server certificate operation started: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: failed to add server certificate for project=${projectId} instance=${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { addServerCertificate };
// [END sqladmin_v1beta4_sqlinstancesservice_add_server_certificate]