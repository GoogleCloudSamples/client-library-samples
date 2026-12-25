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

// [START composer_v1beta1_environments_userworkloadsconfigmap_delete]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow').v1beta1;

const client = new EnvironmentsClient();

/**
 * Deletes a user workloads ConfigMap from a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment (for example, 'example-environment-id').
 * @param {string} userWorkloadsConfigMapId - The ID of the user workloads ConfigMap to delete (for example, 'example-config-map-id').
 */
async function deleteUserWorkloadsConfigMap(projectId, locationId, environmentId, userWorkloadsConfigMapId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/environments/${environmentId}/userWorkloadsConfigMaps/${userWorkloadsConfigMapId}`;
    await client.deleteUserWorkloadsConfigMap({name});
    console.log(`Successfully deleted user workloads ConfigMap: ${name}`);
  } catch (err) {
    console.error(`error: failed to delete user workloads ConfigMap ${userWorkloadsConfigMapId} in project ${projectId}, location ${locationId}, environment ${environmentId}: ${err.message}`);
    throw err;
  }
}

module.exports = { deleteUserWorkloadsConfigMap };
// [END composer_v1beta1_environments_userworkloadsconfigmap_delete]