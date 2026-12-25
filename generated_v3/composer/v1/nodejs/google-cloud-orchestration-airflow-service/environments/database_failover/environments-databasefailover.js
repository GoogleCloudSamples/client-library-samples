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

// [START composer_v1_environments_database_failover]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Use the databaseFailover method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the environment is located.
 * @param {string} environmentId - The ID of the Cloud Composer environment. Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
 */
async function databaseFailover(projectId, locationId, environmentId) {
  try {
    const environment = client.environmentPath(
      projectId,
      locationId,
      environmentId
    );

    const [operation] = await client.databaseFailover({
      environment,
    });

    console.log(`Database failover operation initiated: ${operation.name}`);

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log('Database failover completed successfully.');
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Environment not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Database failover precondition failed: ${err.message}`);
    } else {
      console.error(`Database failover encountered an error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { databaseFailover };
// [END composer_v1_environments_database_failover]