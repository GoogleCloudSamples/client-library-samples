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

// [START sqladmin_v1beta4_sqlinstancesservice_verify_external_sync_settings]
'use strict';

const {v1beta4} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new v1beta4.SqlInstancesServiceClient({fallback: true});

/**
 * Verifies external sync settings for a Cloud SQL instance.
 *
 * @param {string} projectId - Project ID of the project that contains the instance.
 * @param {string} instanceId - Cloud SQL instance ID. This does not include the project ID.
 */
async function verifyExternalSyncSettings(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      verifyConnectionOnly: true,
      syncMode: 'ONLINE',
    };

    const [response] = await client.verifyExternalSyncSettings(request);

    const errorCount = response.errors ? response.errors.length : 0;
    const warningCount = response.warnings ? response.warnings.length : 0;
    console.log(`Kind: ${response.kind}`);
    console.log(`Errors: ${errorCount}`);
    for (const syncError of response.errors || []) {
      console.log(`- Type: ${syncError.type}`);
    }
    console.log(`Warnings: ${warningCount}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance ${instanceId} was not found in project ${projectId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for instance ${instanceId} in project ${projectId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for instance ${instanceId} in project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: External sync verification failed for instance ${instanceId} in project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { verifyExternalSyncSettings };
// [END sqladmin_v1beta4_sqlinstancesservice_verify_external_sync_settings]