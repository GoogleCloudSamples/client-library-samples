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

// [START migrationcenter_v1_migrationcenter_importjob_delete]
'use strict';

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');
const {status} = require('@grpc/grpc-js');

const client = new MigrationCenterClient();

/**
 * Use the deleteImportJob method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the import job (for example, 'us-central1').
 * @param {string} importJobId - The identifier of the ImportJob to delete.
 */
async function deleteImportJob(projectId, locationId, importJobId) {
  const name = `projects/${projectId}/locations/${locationId}/importJobs/${importJobId}`;

  try {
    const request = {
      name,
    };

    // DeleteImportJob initiates a long-running operation.
    const [operation] = await client.deleteImportJob(request);
    await operation.promise();

    console.log(`Deleted import job: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Import job not found: ${name}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Precondition failed for import job deletion: ${err.message}`);
    } else {
      console.error(`API error deleting import job: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteImportJob };
// [END migrationcenter_v1_migrationcenter_importjob_delete]