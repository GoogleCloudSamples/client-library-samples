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

// [START composer_v1_environments_environment_create]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');

const client = new EnvironmentsClient();

/**
 * Creates a Cloud Composer environment.
 *
 * @param {string} projectId - The ID of the Google Cloud project where the Cloud Composer environment is created.
 * @param {string} locationId - The Google Cloud region for the Cloud Composer environment (for example, 'us-central1').
 * @param {string} environmentId - The caller-chosen identifier for the environment. Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
 * @param {string} serviceAccount - The email address of the Google Cloud service account used by the environment nodes.
 */
async function createEnvironment(projectId, locationId, environmentId, serviceAccount) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const environment = {
      name: `projects/${projectId}/locations/${locationId}/environments/${environmentId}`,
      config: {
        nodeConfig: {
          serviceAccount,
        },
      },
    };

    const [operation] = await client.createEnvironment({
      parent,
      environment,
    });

    const [response] = await operation.promise();
    console.log(`Created environment: ${response.name}`);
    console.log(`State: ${response.state}`);
    console.log(`UUID: ${response.uuid}`);
  } catch (err) {
    console.error(
      `error: createEnvironment failed for project=${projectId} location=${locationId} environment=${environmentId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { createEnvironment };
// [END composer_v1_environments_environment_create]