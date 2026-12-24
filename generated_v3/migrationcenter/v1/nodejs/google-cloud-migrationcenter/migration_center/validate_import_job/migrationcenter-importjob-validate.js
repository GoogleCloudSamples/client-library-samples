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

// [START migrationcenter_v1_migrationcenter_validate_import_job]
'use strict';

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');
const {status} = require('@grpc/grpc-js');

const client = new MigrationCenterClient();

/**
 * Validates a Migration Center import job.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Migration Center import job resides.
 * @param {string} importJobId - The ID of the import job to validate.
 */
async function validateImportJob(projectId, locationId, importJobId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/importJobs/${importJobId}`;

    // Initiate the long-running operation to validate the import job.
    const [operation] = await client.validateImportJob({name});
    await operation.promise();

    const [importJob] = await client.getImportJob({name});

    console.log(`Resource ID: ${importJob.name}`);
    console.log(`Display Name: ${importJob.displayName}`);
    if (importJob.createTime && importJob.createTime.seconds) {
      const created = new Date(Number(importJob.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${created}`);
    }
    console.log(`Asset Source: ${importJob.assetSource}`);
    console.log(`State: ${importJob.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Import job not found for project=${projectId}, location=${locationId}, importJob=${importJobId}: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Validation precondition failed for project=${projectId}, location=${locationId}, importJob=${importJobId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to validate import job for project=${projectId}, location=${locationId}, importJob=${importJobId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = {validateImportJob};
// [END migrationcenter_v1_migrationcenter_validate_import_job]