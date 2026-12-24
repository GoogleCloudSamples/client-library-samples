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

// [START composer_v1_environments_userworkloadssecret_update]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Updates a user workloads Secret in a Cloud Composer 3 environment.
 *
 * @param {string} projectId - The ID of the Google Cloud project that contains the Cloud Composer environment.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located.
 * @param {string} environmentId - The ID of the Cloud Composer environment.
 * @param {string} userWorkloadsSecretId - The ID of the user workloads Secret to update.
 */
async function updateUserWorkloadsSecret(projectId, locationId, environmentId, userWorkloadsSecretId) {
  try {
    const secretName = `projects/${projectId}/locations/${locationId}/environments/${environmentId}/userWorkloadsSecrets/${userWorkloadsSecretId}`;

    // Verify the secret exists before updating because the API performs a full replacement
    await client.getUserWorkloadsSecret({name: secretName});

    // Provide the complete set of key-value pairs; data values must be base64-encoded strings
    const userWorkloadsSecret = {
      name: secretName,
      data: {
        'example-key': Buffer.from('example-value').toString('base64'),
      },
    };

    const [response] = await client.updateUserWorkloadsSecret({
      userWorkloadsSecret,
    });

    console.log(`Updated user workloads secret: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: User workloads secret not found (project=${projectId}, location=${locationId}, environment=${environmentId}, secret=${userWorkloadsSecretId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (project=${projectId}, location=${locationId}, environment=${environmentId}, secret=${userWorkloadsSecretId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update user workloads secret (project=${projectId}, location=${locationId}, environment=${environmentId}, secret=${userWorkloadsSecretId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateUserWorkloadsSecret };
// [END composer_v1_environments_userworkloadssecret_update]