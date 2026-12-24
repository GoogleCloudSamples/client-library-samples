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

// [START composer_v1beta1_environments_userworkloadsconfigmap_create]
'use strict';

const {EnvironmentsClient} =
  require('@google-cloud/orchestration-airflow').v1beta1;

const client = new EnvironmentsClient();

/**
 * Creates a user workloads ConfigMap in a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the environment is located (for example, 'us-central1').
 * @param {string} environmentId - The ID of an existing Cloud Composer 3 environment (for example, 'example-environment').
 * @param {string} userWorkloadsConfigMapId - The caller-chosen identifier for the user workloads ConfigMap (for example, 'example-config-map').
 */
async function createUserWorkloadsConfigMap(
  projectId,
  locationId,
  environmentId,
  userWorkloadsConfigMapId
) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;
    const userWorkloadsConfigMap = {
      name: `${parent}/userWorkloadsConfigMaps/${userWorkloadsConfigMapId}`,
      data: {
        config_key: 'config_value',
      },
    };

    const [response] = await client.createUserWorkloadsConfigMap({
      parent,
      userWorkloadsConfigMap,
    });

    console.log(`Created user workloads ConfigMap: ${response.name}`);
    console.log(`Data: ${JSON.stringify(response.data)}`);
  } catch (err) {
    console.error(
      `error: failed to create user workloads ConfigMap (project=${projectId}, location=${locationId}, environment=${environmentId}, configMap=${userWorkloadsConfigMapId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {createUserWorkloadsConfigMap};
// [END composer_v1beta1_environments_userworkloadsconfigmap_create]