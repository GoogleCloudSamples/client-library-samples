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

// [START composer_v1beta1_environments_workloads_list]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Lists workloads for a specified Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located (for example, 'us-central1').
 * @param {string} environmentId - The caller-specified ID of the Cloud Composer environment (for example, 'example-environment'). Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
 */
async function listWorkloads(projectId, locationId, environmentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;

    const request = {
      parent,
    };

    const [workloads] = await client.listWorkloads(request);

    console.log(`Found ${workloads.length} workloads:`);
    for (const workload of workloads) {
      console.log(`- Name: ${workload.name}, Type: ${workload.type}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Environment not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else {
      console.error(`Failed to list workloads: ${err.message}`);
    }
  }
}

module.exports = { listWorkloads };
// [END composer_v1beta1_environments_workloads_list]