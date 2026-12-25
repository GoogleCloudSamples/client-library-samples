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

// [START datamigration_v1_datamigrationservice_start_migration_job]
'use strict';

const {DataMigrationServiceClient} = require('@google-cloud/dms');
const {status} = require('@grpc/grpc-js');

const client = new DataMigrationServiceClient();

/**
 * Starts an existing migration job and waits for the operation to complete.
 *
 * @param {string} projectId - The Google Cloud project ID containing the migration job.
 * @param {string} locationId - The Google Cloud region where the migration job is located.
 * @param {string} migrationJobId - The identifier of the migration job to start.
 */
async function startMigrationJob(projectId, locationId, migrationJobId) {
  try {
    const name = client.migrationJobPath(projectId, locationId, migrationJobId);
    const [operation] = await client.startMigrationJob({
      name,
      skipValidation: true,
    });

    // StartMigrationJob is a long-running operation; wait for completion.
    const [response] = await operation.promise();

    console.log(`Migration job started: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds !== undefined) {
      const createdAt = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    console.log(`State: ${response.state}`);
    console.log(`Type: ${response.type}`);
  } catch (err) {
    const context = `projectId=${projectId} locationId=${locationId} migrationJobId=${migrationJobId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Migration job not found (${context}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Migration job cannot be started in its current state (${context}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API error (code ${err.code}, ${context}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (${context}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { startMigrationJob };
// [END datamigration_v1_datamigrationservice_start_migration_job]