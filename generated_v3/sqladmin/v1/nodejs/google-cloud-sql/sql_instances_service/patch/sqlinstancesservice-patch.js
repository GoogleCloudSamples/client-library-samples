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

// [START sqladmin_v1_sqlinstancesservice_patch]
'use strict';

const {SqlInstancesServiceClient, SqlOperationsServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});
const operationsClient = new SqlOperationsServiceClient({fallback: true});

/**
 * Updates settings of an existing Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID (excluding the project ID).
 */
async function patch(projectId, instanceId) {
  try {
    // Define a safe and reversible update to avoid an instance restart
    const databaseInstance = {
      settings: {
        userLabels: {
          env: 'test',
        },
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body: databaseInstance,
    };

    let [operation] = await client.patch(request);
    console.log(`Patch operation initiated: ${operation.name}`);

    // Cloud SQL operations are asynchronous; poll until completion
    while (operation.status !== 'DONE' && operation.status !== 3) {
      await new Promise((resolve) => setTimeout(resolve, 3000));
      [operation] = await operationsClient.get({
        project: projectId,
        operation: operation.name,
      });
    }

    if (operation.error?.errors?.length) {
      const messages = operation.error.errors.map((e) => e.message || e.code).join('; ');
      throw new Error(`Operation ${operation.name} failed: ${messages}`);
    }

    console.log(`Instance ${instanceId} successfully patched. Status: ${operation.status}`);
  } catch (err) {
    console.error(`error: failed to patch Cloud SQL instance ${instanceId} in project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { patch };
// [END sqladmin_v1_sqlinstancesservice_patch]