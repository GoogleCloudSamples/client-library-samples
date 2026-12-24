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

// [START composer_v1_environments_environment_update]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Updates the labels of an existing Cloud Composer environment.
 *
 * @param {string} projectId - The ID of the Google Cloud project containing the Cloud Composer environment.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment to update. Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
 */
async function updateEnvironment(projectId, locationId, environmentId) {
  try {
    const environmentName = client.environmentPath(
      projectId,
      locationId,
      environmentId
    );

    // Set labels to demonstrate a non-disruptive update
    const environment = {
      name: environmentName,
      labels: {
        env: 'test',
      },
    };

    // Specify the fields to update
    const updateMask = {
      paths: ['labels'],
    };

    const request = {
      name: environmentName,
      environment,
      updateMask,
    };

    // UpdateEnvironment is a long-running operation; wait for it to complete
    const [operation] = await client.updateEnvironment(request);
    const [response] = await operation.promise();

    console.log(`Environment updated: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Create Time: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Labels: ${JSON.stringify(response.labels || {})}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (
      err.code === status.NOT_FOUND ||
      err.code === status.FAILED_PRECONDITION ||
      err.code === status.INVALID_ARGUMENT
    ) {
      console.error(
        `error: updateEnvironment failed for project=${projectId}, location=${locationId}, environment=${environmentId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateEnvironment };
// [END composer_v1_environments_environment_update]