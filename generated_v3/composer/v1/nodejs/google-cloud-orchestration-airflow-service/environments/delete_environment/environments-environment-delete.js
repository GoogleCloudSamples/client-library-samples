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

// [START composer_v1_environments_environment_delete]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Deletes an existing Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located.
 * @param {string} environmentId - The caller-chosen identifier of the Cloud Composer environment to delete. It must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen. Do not use aliases.
 */
async function deleteEnvironment(projectId, locationId, environmentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;

    // Initiates environment deletion, returning a long-running operation
    const [operation] = await client.deleteEnvironment({name});
    console.log(`Deletion initiated for operation: ${operation.name}`);

    // Wait for the long-running operation to complete
    await operation.promise();
    console.log(`Environment ${name} deleted successfully.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: environment not found (project=${projectId}, location=${locationId}, environment=${environmentId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: operation rejected due to state precondition (project=${projectId}, location=${locationId}, environment=${environmentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, environment=${environmentId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete environment (project=${projectId}, location=${locationId}, environment=${environmentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteEnvironment };
// [END composer_v1_environments_environment_delete]