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

// [START sqladmin_v1_sqlinstancesservice_delete]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Deletes a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID of the project containing the Cloud SQL instance to delete.
 * @param {string} instanceId - The Cloud SQL instance ID to delete, excluding the project ID (for example, 'example-instance').
 */
async function deleteInstance(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [operation] = await client.delete(request);
    console.log(
      `Deletion initiated for instance ${instanceId}. Operation: ${operation.name}`
    );
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Cloud SQL instance ${instanceId} was not found in project ${projectId}.`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Precondition failed for instance ${instanceId} in project ${projectId}. Ensure deletion protection is disabled.`
      );
    } else {
      console.error(
        `error: Failed to delete Cloud SQL instance ${instanceId} in project ${projectId}: ${err.message || err}`
      );
    }
    throw err;
  }
}

module.exports = {deleteInstance, delete: deleteInstance};
// [END sqladmin_v1_sqlinstancesservice_delete]