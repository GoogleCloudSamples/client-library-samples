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

// [START composer_v1_environments_userworkloadssecret_get]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Retrieves an existing user workloads Secret from a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} environmentId - The ID of the Cloud Composer environment (for example, 'example-environment-id').
 * @param {string} userWorkloadsSecretId - The ID of the user workloads Secret to retrieve (for example, 'example-userworkloadssecret-id').
 */
async function getUserWorkloadsSecret(projectId, locationId, environmentId, userWorkloadsSecretId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/environments/${environmentId}/userWorkloadsSecrets/${userWorkloadsSecretId}`;

    const [secret] = await client.getUserWorkloadsSecret({name});

    console.log(`Retrieved user workloads Secret: ${secret.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: User workloads Secret not found (project=${projectId}, location=${locationId}, environment=${environmentId}, secret=${userWorkloadsSecretId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing user workloads Secret (project=${projectId}, location=${locationId}, environment=${environmentId}, secret=${userWorkloadsSecretId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve user workloads Secret (project=${projectId}, location=${locationId}, environment=${environmentId}, secret=${userWorkloadsSecretId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getUserWorkloadsSecret };
// [END composer_v1_environments_userworkloadssecret_get]