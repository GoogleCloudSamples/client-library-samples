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

// [START sqladmin_v1_sqlinstancesservice_rotate_server_certificate]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Rotates the server certificate for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The caller-chosen identifier of the Cloud SQL instance (excluding the project ID).
 */
async function rotateServerCertificate(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      body: {
        rotateServerCertificateContext: {
          kind: 'sql#rotateServerCertificateContext',
        },
      },
    };

    // Rotate the server certificate to activate the previously added certificate
    const [operation] = await client.rotateServerCertificate(request);
    console.log(`Server certificate rotation initiated. Operation name: ${operation.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND || err.code === 404) {
      console.error(`error: Instance ${instanceId} not found in project ${projectId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION || err.code === 412) {
      console.error(`error: Precondition failed for certificate rotation on instance ${instanceId} in project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: Failed to rotate server certificate for instance ${instanceId} in project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { rotateServerCertificate };
// [END sqladmin_v1_sqlinstancesservice_rotate_server_certificate]