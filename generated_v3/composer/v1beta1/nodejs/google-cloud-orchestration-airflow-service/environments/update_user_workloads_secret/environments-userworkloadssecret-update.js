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

// [START composer_v1beta1_environments_userworkloadssecret_update]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Updates a user workloads Secret in a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud Composer environment.
 * @param {string} locationId - The Google Cloud region hosting the Cloud Composer environment (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment.
 * @param {string} userWorkloadsSecretId - The ID of the user workloads Secret to update.
 */
async function updateUserWorkloadsSecret(projectId, locationId, environmentId, userWorkloadsSecretId) {
  try {
    const secretPath = `projects/${projectId}/locations/${locationId}/environments/${environmentId}/userWorkloadsSecrets/${userWorkloadsSecretId}`;

    // Intentional exception to single-target rules: Perform a read-modify-write flow
    // because updateUserWorkloadsSecret performs a full replacement and lacks an update mask.
    const [existingSecret] = await client.getUserWorkloadsSecret({
      name: secretPath,
    });

    // Note: getUserWorkloadsSecret clears secret values in the response, so replace data with valid base64-encoded values.
    const userWorkloadsSecret = {
      name: existingSecret.name || secretPath,
      data: {
        'example-key': Buffer.from('example-secret-value').toString('base64'),
      },
    };

    const [response] = await client.updateUserWorkloadsSecret({
      userWorkloadsSecret,
    });

    const dataKeys = Object.keys(response.data || {}).sort().join(', ');
    console.log(`Data keys: ${dataKeys}`);
    console.log(`Name: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: user workloads secret not found (project=${projectId}, location=${locationId}, environment=${environmentId}, secret=${userWorkloadsSecretId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument updating user workloads secret (project=${projectId}, location=${locationId}, environment=${environmentId}, secret=${userWorkloadsSecretId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to update user workloads secret (project=${projectId}, location=${locationId}, environment=${environmentId}, secret=${userWorkloadsSecretId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateUserWorkloadsSecret };
// [END composer_v1beta1_environments_userworkloadssecret_update]