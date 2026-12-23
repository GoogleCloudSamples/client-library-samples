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

// [START sqladmin_v1_sqlinstancesservice_start_external_sync]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Starts an external sync operation for a Cloud SQL replica instance.
 *
 * @param {string} projectId - The ID of the Google Cloud project that contains the instance.
 * @param {string} instanceId - The caller-chosen Cloud SQL instance ID. This does not include the project ID.
 * @param {string} syncMode - The external sync mode (for example, ONLINE or OFFLINE).
 */
async function startExternalSync(projectId, instanceId, syncMode) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      syncMode: syncMode,
    };

    // Initiate external data synchronization
    const [operation] = await client.startExternalSync(request);
    console.log(`External sync operation started: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
    return operation;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Cloud SQL instance ${instanceId} not found in project ${projectId}.`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Instance is not ready for external sync: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided for external sync: ${err.message}`);
    } else {
      console.error(`API error occurred: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { startExternalSync };
// [END sqladmin_v1_sqlinstancesservice_start_external_sync]