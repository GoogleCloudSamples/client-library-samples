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

// [START composer_v1_environments_userworkloadsconfigmap_update]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Updates a user workloads ConfigMap in a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment resides.
 * @param {string} environmentId - The identifier of the Cloud Composer environment.
 * @param {string} userWorkloadsConfigMapId - The identifier of the user workloads ConfigMap to update.
 */
async function updateUserWorkloadsConfigMap(projectId, locationId, environmentId, userWorkloadsConfigMapId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/environments/${environmentId}/userWorkloadsConfigMaps/${userWorkloadsConfigMapId}`;

    // Intentional exception to single-target rules: UpdateUserWorkloadsConfigMap performs a full-replacement PUT
    // without an update_mask, requiring a get-then-update flow to preserve existing key-value configurations.
    const [existingConfigMap] = await client.getUserWorkloadsConfigMap({name});

    const userWorkloadsConfigMap = {
      name,
      data: {
        ...existingConfigMap.data,
        example_key: 'updated_value',
      },
    };

    const [response] = await client.updateUserWorkloadsConfigMap({
      userWorkloadsConfigMap,
    });

    console.log(`Updated user workloads ConfigMap: ${response.name}`);
    console.log(`Data: ${JSON.stringify(response.data)}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: ConfigMap not found (project=${projectId}, location=${locationId}, environment=${environmentId}, configMap=${userWorkloadsConfigMapId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (project=${projectId}, location=${locationId}, environment=${environmentId}, configMap=${userWorkloadsConfigMapId}): ${err.message}`);
    } else {
      console.error(`error: Google API error (${err.code}) (project=${projectId}, location=${locationId}, environment=${environmentId}, configMap=${userWorkloadsConfigMapId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateUserWorkloadsConfigMap };
// [END composer_v1_environments_userworkloadsconfigmap_update]