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

// [START composer_v1beta1_environments_environment_get]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Retrieves a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment resides (for example, 'us-central1').
 * @param {string} environmentId - The caller-chosen identifier of the Cloud Composer environment.
 */
async function getEnvironment(projectId, locationId, environmentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;

    const [environment] = await client.getEnvironment({name});

    console.log(`Retrieved environment: ${environment.name}`);
    console.log(`State: ${environment.state}`);
    console.log(`Airflow URI: ${environment.config?.airflowUri}`);

    return environment;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Environment not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Failed to retrieve environment: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getEnvironment };
// [END composer_v1beta1_environments_environment_get]