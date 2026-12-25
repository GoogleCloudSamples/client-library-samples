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

// [START sqladmin_v1beta4_sqlinstancesservice_rotate_server_ca]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Use the rotateServerCa method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID. This does not include the project ID.
 */
async function rotateServerCa(projectId, instanceId) {
  try {
    // Leave nextVersion unspecified to rotate to the most recently added server CA version.
    const body = {
      rotateServerCaContext: {},
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [operation] = await client.rotateServerCa(request);

    console.log(`Server CA rotation initiated for instance: ${instanceId}`);
    console.log(`Operation name: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance ${instanceId} not found in project ${projectId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed for instance ${instanceId} in project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: Failed to rotate server CA for instance ${instanceId} in project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { rotateServerCa };
// [END sqladmin_v1beta4_sqlinstancesservice_rotate_server_ca]