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

// [START composer_v1beta1_environments_userworkloadssecret_get]
'use strict';

const {v1beta1} = require('@google-cloud/orchestration-airflow');

const client = new v1beta1.EnvironmentsClient();

/**
 * Retrieves a user workloads Secret from a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the environment is located (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment (for example, 'example-environment').
 * @param {string} userWorkloadsSecretId - The ID of the user workloads Secret (for example, 'example-secret').
 */
async function getUserWorkloadsSecret(projectId, locationId, environmentId, userWorkloadsSecretId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/environments/${environmentId}/userWorkloadsSecrets/${userWorkloadsSecretId}`;

    const [secret] = await client.getUserWorkloadsSecret({name});

    console.log(`Retrieved user workloads Secret: ${secret.name}`);
  } catch (err) {
    console.error(
      `error: failed to retrieve user workloads secret ${userWorkloadsSecretId} in project ${projectId}, location ${locationId}, environment ${environmentId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getUserWorkloadsSecret };
// [END composer_v1beta1_environments_userworkloadssecret_get]