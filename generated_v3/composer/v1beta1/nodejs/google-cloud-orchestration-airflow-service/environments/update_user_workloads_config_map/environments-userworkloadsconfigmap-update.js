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

// [START composer_v1beta1_environments_userworkloadsconfigmap_update]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Updates a user workloads ConfigMap in a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located.
 * @param {string} environmentId - The ID of the Cloud Composer environment.
 * @param {string} userWorkloadsConfigMapId - The ID of the user workloads ConfigMap to update.
 */
async function updateUserWorkloadsConfigMap(projectId, locationId, environmentId, userWorkloadsConfigMapId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/environments/${environmentId}/userWorkloadsConfigMaps/${userWorkloadsConfigMapId}`;

    // Cloud Composer updateUserWorkloadsConfigMap performs a full replacement.
    // Retrieve the existing ConfigMap to preserve existing key-value pairs.
    const [existingConfigMap] = await client.getUserWorkloadsConfigMap({name});

    const userWorkloadsConfigMap = {
      name,
      data: {
        ...(existingConfigMap.data || {}),
        example_key: 'updated_value',
      },
    };

    const [response] = await client.updateUserWorkloadsConfigMap({
      userWorkloadsConfigMap,
    });

    console.log('Updated user workloads ConfigMap:');
    console.log(`Data: ${JSON.stringify(response.data)}`);
    console.log(`Name: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: ConfigMap not found (projectId=${projectId}, locationId=${locationId}, environmentId=${environmentId}, userWorkloadsConfigMapId=${userWorkloadsConfigMapId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, locationId=${locationId}, environmentId=${environmentId}, userWorkloadsConfigMapId=${userWorkloadsConfigMapId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update user workloads ConfigMap (projectId=${projectId}, locationId=${locationId}, environmentId=${environmentId}, userWorkloadsConfigMapId=${userWorkloadsConfigMapId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateUserWorkloadsConfigMap };
// [END composer_v1beta1_environments_userworkloadsconfigmap_update]