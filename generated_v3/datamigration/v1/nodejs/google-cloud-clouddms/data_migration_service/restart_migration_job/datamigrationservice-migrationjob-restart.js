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

'use strict';

// [START datamigration_v1_datamigrationservice_restart_migration_job]

const {DataMigrationServiceClient} = require('@google-cloud/dms');
const {status} = require('@grpc/grpc-js');

const client = new DataMigrationServiceClient();

/**
 * Restarts a stopped or failed migration job.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the migration job resides.
 * @param {string} migrationJobId - The identifier of the migration job to restart.
 */
async function restartMigrationJob(projectId, locationId, migrationJobId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/migrationJobs/${migrationJobId}`;

    // Skip pre-restart validation to prevent failures caused by unreachable test source databases.
    const [operation] = await client.restartMigrationJob({
      name,
      skipValidation: true,
    });
    const [response] = await operation.promise();

    console.log(`Restarted migration job: ${response.name}`);
    console.log(`Phase: ${response.phase}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the migration job exists and the identifier is correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the migration job is in a stopped or failed state before restarting: ${err.message}`
      );
    } else {
      console.error(
        `Error: RestartMigrationJob failed for migration job ${migrationJobId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END datamigration_v1_datamigrationservice_restart_migration_job]

module.exports = { restartMigrationJob };