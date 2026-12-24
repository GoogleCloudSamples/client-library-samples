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

// [START composer_v1beta1_environments_load_snapshot]
'use strict';

const {v1beta1} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.EnvironmentsClient();

/**
 * Loads a snapshot into an existing Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the Cloud Composer environment.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located (for example, us-central1).
 * @param {string} environmentId - The ID of the target Cloud Composer environment.
 * @param {string} snapshotPath - The Cloud Storage path to a snapshot to load (for example, 'gs://example-bucket/snapshots/example-snapshot').
 */
async function loadSnapshot(projectId, locationId, environmentId, snapshotPath) {
  const environment = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;
  try {
    const request = {
      environment,
      snapshotPath,
    };

    // Initialize the long-running operation to load the snapshot
    const [operation] = await client.loadSnapshot(request);

    // Wait for the long-running operation to complete
    await operation.promise();

    console.log(`Snapshot loaded successfully into environment: ${environment}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Environment or snapshot not found for project=${projectId}, location=${locationId}, environment=${environmentId}, snapshotPath=${snapshotPath}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Environment not in a valid state to load snapshot for project=${projectId}, location=${locationId}, environment=${environmentId}, snapshotPath=${snapshotPath}: ${err.message}`);
    } else {
      console.error(`error: Failed to load snapshot for project=${projectId}, location=${locationId}, environment=${environmentId}, snapshotPath=${snapshotPath}: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { loadSnapshot };
// [END composer_v1beta1_environments_load_snapshot]