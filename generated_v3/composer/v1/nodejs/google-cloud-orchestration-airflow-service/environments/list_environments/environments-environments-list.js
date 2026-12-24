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

// [START composer_v1_environments_environments_list]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Lists Cloud Composer environments in a specified location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region hosting the Composer environments (for example, us-central1).
 */
async function listEnvironments(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [environments] = await client.listEnvironments({parent});

    console.log(`Retrieved ${environments.length} environment(s):`);
    for (const environment of environments) {
      console.log(`- Name: ${environment.name}`);
      console.log(`  State: ${environment.state}`);
      console.log(`  Airflow URI: ${environment.config?.airflowUri ?? 'N/A'}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource location not found for project ${projectId} in location ${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied listing Cloud Composer environments for project ${projectId} in location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to list Cloud Composer environments for project ${projectId} in location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listEnvironments };
// [END composer_v1_environments_environments_list]