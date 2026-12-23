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

// [START composer_v1_environments_fetch_database_properties]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Use the fetchDatabaseProperties method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} environmentId - The caller-specified ID of an existing Cloud Composer environment (for example, 'example-environment'). Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
 */
async function fetchDatabaseProperties(projectId, locationId, environmentId) {
  try {
    const environment = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;

    const [response] = await client.fetchDatabaseProperties({
      environment,
    });

    console.log(`Primary GCE zone: ${response.primaryGceZone}`);
    console.log(`Secondary GCE zone: ${response.secondaryGceZone}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Environment ${environmentId} not found in ${locationId}.`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing environment ${environmentId}.`);
    } else {
      console.error(`API error encountered: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { fetchDatabaseProperties };
// [END composer_v1_environments_fetch_database_properties]