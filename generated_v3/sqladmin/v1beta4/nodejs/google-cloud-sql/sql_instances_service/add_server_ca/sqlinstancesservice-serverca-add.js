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

// [START sqladmin_v1beta4_sqlinstancesservice_add_server_ca]
'use strict';

const {google} = require('googleapis');

/**
 * Adds a new server certificate authority (CA) to a Cloud SQL instance.
 *
 * @param {string} projectId - Project ID of the project that contains the instance.
 * @param {string} instanceId - Cloud SQL instance ID. This does not include the project ID.
 */
async function addServerCa(projectId, instanceId) {
  try {
    const auth = new google.auth.GoogleAuth({
      scopes: ['https://www.googleapis.com/auth/cloud-platform'],
    });
    const sqladmin = google.sqladmin({version: 'v1beta4', auth});

    // Initiate the long-running operation to add a new server CA.
    const {data: operation} = await sqladmin.instances.addServerCa({
      project: projectId,
      instance: instanceId,
    });
    console.log(`AddServerCa operation initiated: ${operation.name}`);

    // Poll the operation until completion.
    let currentOperation = operation;
    while (currentOperation.status !== 'DONE') {
      await new Promise((resolve) => setTimeout(resolve, 5000));

      const {data: refreshedOperation} = await sqladmin.operations.get({
        project: projectId,
        operation: currentOperation.name,
      });
      currentOperation = refreshedOperation;
    }

    if (currentOperation.error?.errors?.length) {
      const details = currentOperation.error.errors
        .map((e) => e.message)
        .join(', ');
      throw new Error(`AddServerCa operation failed: ${details}`);
    }

    console.log(`Server CA added successfully for instance: ${instanceId}`);
    return currentOperation;
  } catch (err) {
    console.error(
      `error: failed to add server CA for instance ${instanceId} in project ${projectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { addServerCa };
// [END sqladmin_v1beta4_sqlinstancesservice_add_server_ca]