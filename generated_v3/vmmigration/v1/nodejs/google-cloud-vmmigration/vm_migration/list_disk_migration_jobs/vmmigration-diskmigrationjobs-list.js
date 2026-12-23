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

// [START vmmigration_v1_vmmigration_diskmigrationjobs_list]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Lists disk migration jobs for a given source.
 *
 * @param {string} projectId - The ID of the Google Cloud project hosting the migration source.
 * @param {string} locationId - The Google Cloud region where the migration source is located.
 * @param {string} sourceId - The identifier of the migration Source containing disk migration jobs.
 */
async function listDiskMigrationJobs(projectId, locationId, sourceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/sources/${sourceId}`;
    const [jobs] = await client.listDiskMigrationJobs({parent});

    if (!jobs || jobs.length === 0) {
      console.log('No disk migration jobs found.');
      return;
    }

    for (const job of jobs) {
      console.log(`Disk migration job name: ${job.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListDiskMigrationJobs request failed for source ${sourceId} at location ${locationId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END vmmigration_v1_vmmigration_diskmigrationjobs_list]

module.exports = { listDiskMigrationJobs };