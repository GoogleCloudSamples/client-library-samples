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

// [START composer_v1beta1_environments_userworkloadssecret_delete]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Deletes an existing user workloads Secret from a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} environmentId - The caller-chosen identifier of the Environment (for example, 'example-environment-id').
 * @param {string} userWorkloadsSecretId - The caller-chosen identifier of the UserWorkloadsSecret (for example, 'example-userworkloadssecret-id').
 */
async function deleteUserWorkloadsSecret(projectId, locationId, environmentId, userWorkloadsSecretId) {
  const name = `projects/${projectId}/locations/${locationId}/environments/${environmentId}/userWorkloadsSecrets/${userWorkloadsSecretId}`;

  try {
    const request = {
      name,
    };

    await client.deleteUserWorkloadsSecret(request);
    console.log(`Successfully deleted user workloads Secret: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`User workloads Secret not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while attempting to delete: ${name}`);
    } else if (err.code) {
      console.error(`Google API error code ${err.code}: ${err.message}`);
    } else {
      console.error(`Unexpected error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteUserWorkloadsSecret };
// [END composer_v1beta1_environments_userworkloadssecret_delete]