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

// [START sqladmin_v1_sqlinstancesservice_update]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Updates a Cloud SQL instance by adding or updating a user label.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID (excluding the project ID).
 */
async function update(projectId, instanceId) {
  try {
    // Retrieve the existing instance to preserve resource configuration and versions.
    const [existingInstance] = await client.get({
      project: projectId,
      instance: instanceId,
    });

    // Cloud SQL update performs a full resource replacement.
    const databaseInstance = {
      ...existingInstance,
      settings: {
        ...existingInstance.settings,
        userLabels: {
          ...existingInstance.settings?.userLabels,
          env: 'test',
        },
      },
    };

    const [operation] = await client.update({
      project: projectId,
      instance: instanceId,
      body: databaseInstance,
    });

    console.log(`Update operation initiated: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance ${instanceId} not found in project ${projectId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed updating instance ${instanceId} in project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: Failed to update instance ${instanceId} in project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { update };
// [END sqladmin_v1_sqlinstancesservice_update]