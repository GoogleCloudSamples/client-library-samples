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

// [START datamigration_v1_datamigrationservice_migrationjob_get]
'use strict';

const {DataMigrationServiceClient} = require('@google-cloud/dms');
const {status} = require('@grpc/grpc-js');

const client = new DataMigrationServiceClient();

/**
 * Use the getMigrationJob method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the migration job is located (e.g., 'us-central1').
 * @param {string} migrationJobId - The user-defined identifier of the migration job to retrieve.
 */
async function getMigrationJob(projectId, locationId, migrationJobId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/migrationJobs/${migrationJobId}`;

    const request = {
      name,
    };

    const [migrationJob] = await client.getMigrationJob(request);

    console.log(`Migration job name: ${migrationJob.name}`);
    console.log(`Display name: ${migrationJob.displayName}`);
    console.log(`State: ${migrationJob.state}`);
    console.log(`Type: ${migrationJob.type}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Migration job not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing migration job: ${err.message}`);
    } else {
      console.error(`Error retrieving migration job: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getMigrationJob };
// [END datamigration_v1_datamigrationservice_migrationjob_get]