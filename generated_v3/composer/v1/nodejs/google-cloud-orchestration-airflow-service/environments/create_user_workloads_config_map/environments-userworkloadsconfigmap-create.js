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

// [START composer_v1_environments_userworkloadsconfigmap_create]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Creates a user workloads ConfigMap in a Cloud Composer 3 environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} environmentId - ID of the Environment (for example, 'example-environment-id')
 * @param {string} userWorkloadsConfigMapId - The caller-chosen identifier for the user workloads ConfigMap (for example, 'example-config-map').
 */
async function createUserWorkloadsConfigMap(projectId, locationId, environmentId, userWorkloadsConfigMapId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;
    const userWorkloadsConfigMap = {
      name: `${parent}/userWorkloadsConfigMaps/${userWorkloadsConfigMapId}`,
      data: {
        example_key: 'example_value',
      },
    };

    const request = {
      parent,
      userWorkloadsConfigMap,
    };

    const [response] = await client.createUserWorkloadsConfigMap(request);
    console.log(`Created user workloads ConfigMap: ${response.name}`);
    console.log(`Data keys: ${Object.keys(response.data || {}).sort().join(', ')}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: ConfigMap ${userWorkloadsConfigMapId} already exists in projects/${projectId}/locations/${locationId}/environments/${environmentId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Target environment projects/${projectId}/locations/${locationId}/environments/${environmentId} not found: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for ConfigMap ${userWorkloadsConfigMapId} in projects/${projectId}/locations/${locationId}/environments/${environmentId}: ${err.message}`);
    } else {
      console.error(`error: Failed to create ConfigMap ${userWorkloadsConfigMapId} in projects/${projectId}/locations/${locationId}/environments/${environmentId} (code ${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createUserWorkloadsConfigMap };
// [END composer_v1_environments_userworkloadsconfigmap_create]