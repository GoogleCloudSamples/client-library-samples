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

// [START composer_v1_environments_userworkloadssecret_delete]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');

const client = new EnvironmentsClient();

/**
 * Deletes a user workloads Secret from a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Composer environment is located (for example, 'us-central1').
 * @param {string} environmentId - The caller-chosen ID of the Cloud Composer environment (for example, 'example-environment-id'). Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
 * @param {string} userWorkloadsSecretId - The caller-chosen ID of the user workloads Secret to delete (for example, 'example-userworkloadssecret-id').
 */
async function deleteUserWorkloadsSecret(projectId, locationId, environmentId, userWorkloadsSecretId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/environments/${environmentId}/userWorkloadsSecrets/${userWorkloadsSecretId}`;

    const request = {
      name,
    };

    await client.deleteUserWorkloadsSecret(request);
    console.log(`Deleted user workloads secret: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete user workloads secret ${userWorkloadsSecretId} in environment ${environmentId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteUserWorkloadsSecret };
// [END composer_v1_environments_userworkloadssecret_delete]