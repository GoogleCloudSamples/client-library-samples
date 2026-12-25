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

// [START datamigration_v1_datamigrationservice_migrationjob_delete]
'use strict';

const {DataMigrationServiceClient} = require('@google-cloud/dms');
const {status} = require('@grpc/grpc-js');

const client = new DataMigrationServiceClient();

/**
 * Use the deleteMigrationJob method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) of the migration job.
 * @param {string} migrationJobId - The ID of the migration job to delete.
 */
async function deleteMigrationJob(projectId, locationId, migrationJobId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/migrationJobs/${migrationJobId}`;
    const [operation] = await client.deleteMigrationJob({name});
    await operation.promise();
    console.log(`Deleted migration job: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Migration job not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Migration job cannot be deleted in current state: ${err.message}`);
    } else {
      console.error(`Failed to delete migration job: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteMigrationJob };
// [END datamigration_v1_datamigrationservice_migrationjob_delete]