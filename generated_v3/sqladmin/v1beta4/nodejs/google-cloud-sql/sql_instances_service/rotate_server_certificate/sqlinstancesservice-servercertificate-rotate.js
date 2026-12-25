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

// [START sqladmin_v1beta4_sqlinstancesservice_rotate_server_certificate]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Rotates the server certificate for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID.
 */
async function rotateServerCertificate(projectId, instanceId) {
  try {
    // Omitting nextVersion in rotateServerCertificateContext rotates
    // the server certificate to the most recently added certificate version.
    const body = {
      rotateServerCertificateContext: {},
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body: body,
    };

    const [operation] = await client.rotateServerCertificate(request);
    console.log(`Server certificate rotation initiated.`);
    console.log(`Operation Name: ${operation.name}`);
    console.log(`Status: ${operation.status}`);
    console.log(`Target ID: ${operation.targetId}`);
  } catch (err) {
    console.error(`error: failed to rotate server certificate for instance ${instanceId} in project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { rotateServerCertificate };
// [END sqladmin_v1beta4_sqlinstancesservice_rotate_server_certificate]