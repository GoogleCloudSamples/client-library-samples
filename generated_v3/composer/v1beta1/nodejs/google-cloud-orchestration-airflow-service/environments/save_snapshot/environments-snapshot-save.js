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

// [START composer_v1beta1_environments_save_snapshot]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new EnvironmentsClient();

/**
 * Saves a snapshot of a Cloud Composer environment to Cloud Storage.
 *
 * @param {string} projectId - The ID of the Google Cloud project in which the Cloud Composer environment resides.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located.
 * @param {string} environmentId - The ID of the Cloud Composer environment from which to save the snapshot.
 * @param {string} snapshotLocation - The Cloud Storage location where the snapshot is stored, formatted as 'gs://example-bucket/snapshots'.
 */
async function saveSnapshot(projectId, locationId, environmentId, snapshotLocation) {
  try {
    const environment = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;
    const request = {
      environment,
      snapshotLocation,
    };

    // SaveSnapshot is a long-running operation; await completion.
    const [operation] = await client.saveSnapshot(request);
    const [response] = await operation.promise();

    console.log(`Snapshot saved successfully to: ${response.snapshotPath}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: environment not found (project=${projectId}, location=${locationId}, environment=${environmentId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed (project=${projectId}, location=${locationId}, environment=${environmentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, environment=${environmentId}, snapshotLocation=${snapshotLocation}): ${err.message}`);
    } else {
      console.error(`error: failed to save environment snapshot (project=${projectId}, location=${locationId}, environment=${environmentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { saveSnapshot };
// [END composer_v1beta1_environments_save_snapshot]