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

// [START composer_v1beta1_environments_environment_delete]
'use strict';

const {v1beta1} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.EnvironmentsClient();

/**
 * Deletes a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud Composer environment.
 * @param {string} locationId - The Google Cloud region hosting the Cloud Composer environment (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment to delete. Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
 */
async function deleteEnvironment(projectId, locationId, environmentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;

    // Initiates the long-running operation to delete the environment
    const [operation] = await client.deleteEnvironment({name});
    console.log(`Initiated deletion of environment: ${name}`);

    // Waits for the long-running operation to complete
    await operation.promise();
    console.log(`Successfully deleted environment: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: environment ${environmentId} not found in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: environment ${environmentId} in project ${projectId}, location ${locationId} is in an invalid state for deletion: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting environment ${environmentId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to delete environment ${environmentId} in project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteEnvironment };
// [END composer_v1beta1_environments_environment_delete]