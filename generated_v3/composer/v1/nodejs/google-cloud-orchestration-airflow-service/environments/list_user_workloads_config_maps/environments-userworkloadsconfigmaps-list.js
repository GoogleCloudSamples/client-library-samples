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

// [START composer_v1_environments_userworkloadsconfigmaps_list]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Lists user workloads ConfigMaps in a Cloud Composer 3 environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer 3 environment (for example, 'example-environment-id').
 */
async function listUserWorkloadsConfigMaps(projectId, locationId, environmentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;
    const request = {
      parent,
    };

    const [configMaps] = await client.listUserWorkloadsConfigMaps(request);
    console.log(`Retrieved ${configMaps.length} user workloads ConfigMap(s):`);
    for (const configMap of configMaps) {
      console.log(`- Name: ${configMap.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: environment not found for project=${projectId}, location=${locationId}, environment=${environmentId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId}, location=${locationId}, environment=${environmentId}: ${err.message}`);
    } else {
      console.error(`error: failed to list user workloads ConfigMaps for project=${projectId}, location=${locationId}, environment=${environmentId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listUserWorkloadsConfigMaps };
// [END composer_v1_environments_userworkloadsconfigmaps_list]