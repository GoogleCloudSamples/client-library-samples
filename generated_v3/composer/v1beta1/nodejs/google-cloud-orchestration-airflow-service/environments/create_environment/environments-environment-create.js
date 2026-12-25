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

// [START composer_v1beta1_environments_environment_create]
'use strict';

const {v1beta1} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.EnvironmentsClient({fallback: true});

/**
 * Creates a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the environment is created (for example, 'us-central1').
 * @param {string} environmentId - The caller-specified ID of the environment. Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
 * @param {string} serviceAccount - The Google Cloud service account email used by the environment workloads.
 */
async function createEnvironment(
  projectId,
  locationId,
  environmentId,
  serviceAccount
) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const environment = {
      name: `${parent}/environments/${environmentId}`,
      config: {
        nodeConfig: {
          serviceAccount,
        },
      },
    };

    const request = {
      parent,
      environment,
    };

    // Initialize the long-running operation to create the environment
    const [operation] = await client.createEnvironment(request);

    // Wait for the environment creation operation to complete
    const [response] = await operation.promise();
    console.log(`Created environment: ${response.name}`);
    console.log(`Environment state: ${response.state}`);
    if (response.uuid) {
      console.log(`Environment UUID: ${response.uuid}`);
    }
    if (response.createTime?.seconds) {
      console.log(
        `Creation time: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: Environment already exists for project=${projectId} location=${locationId} environment=${environmentId}: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument provided for project=${projectId} location=${locationId} environment=${environmentId}: ${err.message}`
      );
    } else if (err.code) {
      console.error(
        `error: Google API error code ${err.code} for project=${projectId} location=${locationId} environment=${environmentId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Unexpected error for project=${projectId} location=${locationId} environment=${environmentId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = {createEnvironment};
// [END composer_v1beta1_environments_environment_create]