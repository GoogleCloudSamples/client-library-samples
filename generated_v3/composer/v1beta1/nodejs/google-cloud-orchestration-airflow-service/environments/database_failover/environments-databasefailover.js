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

// [START composer_v1beta1_environments_database_failover]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Use the databaseFailover method
 *
 * @param {string} projectId - The Google Cloud project ID where the Cloud Composer environment resides.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located (for example, 'us-central1').
 * @param {string} environmentId - The resource ID of the existing Cloud Composer environment.
 */
async function databaseFailover(projectId, locationId, environmentId) {
  try {
    const environment = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;

    const request = {
      environment,
    };

    // Database failover is a long-running operation supported on environments with high resilience mode.
    const [operation] = await client.databaseFailover(request);
    console.log(`Database failover operation started: ${operation.name}`);

    await operation.promise();
    console.log(
      `Database failover completed successfully for environment: ${environment}`
    );
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: environment not found for project ${projectId}, location ${locationId}, environment ${environmentId}: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: database failover requires high resilience mode for project ${projectId}, location ${locationId}, environment ${environmentId}: ${err.message}`
      );
    } else {
      console.error(
        `error: database failover failed for project ${projectId}, location ${locationId}, environment ${environmentId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { databaseFailover };
// [END composer_v1beta1_environments_database_failover]