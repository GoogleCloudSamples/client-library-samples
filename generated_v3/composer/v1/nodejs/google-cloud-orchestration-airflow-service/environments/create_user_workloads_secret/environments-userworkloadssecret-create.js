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

// [START composer_v1_environments_userworkloadssecret_create]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Use the createUserWorkloadsSecret method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment (for example, 'example-environment').
 * @param {string} userWorkloadsSecretId - The caller-chosen ID of the user workloads Secret to create (for example, 'example-secret').
 */
async function createUserWorkloadsSecret(projectId, locationId, environmentId, userWorkloadsSecretId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;
    const userWorkloadsSecret = {
      name: `projects/${projectId}/locations/${locationId}/environments/${environmentId}/userWorkloadsSecrets/${userWorkloadsSecretId}`,
      data: {
        example_key: 'ZXhhbXBsZV92YWx1ZQ==',
      },
    };

    const request = {
      parent,
      userWorkloadsSecret,
    };

    const [response] = await client.createUserWorkloadsSecret(request);
    console.log(`Created user workloads secret: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: user workloads secret already exists (projectId=${projectId}, locationId=${locationId}, environmentId=${environmentId}, userWorkloadsSecretId=${userWorkloadsSecretId}): ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: environment not found (projectId=${projectId}, locationId=${locationId}, environmentId=${environmentId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to create user workloads secret (projectId=${projectId}, locationId=${locationId}, environmentId=${environmentId}, userWorkloadsSecretId=${userWorkloadsSecretId}, code=${err.code}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createUserWorkloadsSecret };
// [END composer_v1_environments_userworkloadssecret_create]