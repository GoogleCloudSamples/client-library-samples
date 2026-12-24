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

// [START sqladmin_v1beta4_sqlinstancesservice_patch]
'use strict';

const {SqlInstancesServiceClient, SqlOperationsServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});
const operationsClient = new SqlOperationsServiceClient({fallback: true});

/**
 * Updates settings of a Cloud SQL instance by merging the request with the current configuration.
 *
 * @param {string} projectId - Project ID of the Google Cloud project that contains the instance.
 * @param {string} instanceId - Cloud SQL instance ID. This does not include the project ID.
 */
async function patch(projectId, instanceId) {
  try {
    const body = {
      settings: {
        userLabels: {
          environment: 'production',
        },
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [operation] = await client.patch(request);
    console.log(`Patch operation started: ${operation.name}`);

    let currentOperation = operation;
    while (currentOperation.status !== 'DONE' && currentOperation.status !== 3) {
      await new Promise(resolve => setTimeout(resolve, 5000));
      [currentOperation] = await operationsClient.get({
        project: projectId,
        operation: operation.name,
      });
    }

    if (currentOperation.error && currentOperation.error.errors && currentOperation.error.errors.length > 0) {
      const details = currentOperation.error.errors.map(e => e.message || e.code).join('; ');
      throw new Error(`Patch operation ${currentOperation.name} failed: ${details}`);
    }

    console.log(`Operation ID: ${currentOperation.name}`);
    console.log(`Status: ${currentOperation.status}`);
    console.log(`Target ID: ${currentOperation.targetId}`);
  } catch (err) {
    console.error(`error: Failed to patch Cloud SQL instance ${instanceId} in project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { patch };
// [END sqladmin_v1beta4_sqlinstancesservice_patch]