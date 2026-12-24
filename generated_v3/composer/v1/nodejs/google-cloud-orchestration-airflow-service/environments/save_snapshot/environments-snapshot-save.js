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

// [START composer_v1_environments_save_snapshot]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Saves a snapshot of a Cloud Composer environment to Cloud Storage.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud Composer environment.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment resides (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment from which to create a snapshot.
 * @param {string} snapshotLocation - The Cloud Storage destination URI where the snapshot is stored, in the format 'gs://bucket-name/path'.
 */
async function saveSnapshot(projectId, locationId, environmentId, snapshotLocation) {
  try {
    const environment = client.environmentPath(projectId, locationId, environmentId);
    const request = {
      environment,
      snapshotLocation,
    };

    // Initiates the long-running operation to create a snapshot
    const [operation] = await client.saveSnapshot(request);
    const [response] = await operation.promise();

    console.log(`Snapshot created successfully: ${response.snapshotPath}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: environment not found (project=${projectId}, location=${locationId}, environment=${environmentId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: environment not in valid state (project=${projectId}, location=${locationId}, environment=${environmentId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error [code ${err.code}] (project=${projectId}, location=${locationId}, environment=${environmentId}, snapshotLocation=${snapshotLocation}): ${err.message}`);
    } else {
      console.error(`error: unexpected failure saving snapshot (project=${projectId}, location=${locationId}, environment=${environmentId}, snapshotLocation=${snapshotLocation}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { saveSnapshot };
// [END composer_v1_environments_save_snapshot]