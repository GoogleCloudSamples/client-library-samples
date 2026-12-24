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

// [START migrationcenter_v1_migrationcenter_importdatafiles_list]
'use strict';

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');
const {status} = require('@grpc/grpc-js');

const client = new MigrationCenterClient();

/**
 * Lists import data files for a specified Migration Center import job.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} importJobId - The caller-chosen identifier of the parent import job.
 */
async function listImportDataFiles(projectId, locationId, importJobId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/importJobs/${importJobId}`;

    const [importDataFiles] = await client.listImportDataFiles({
      parent,
    });

    for (const file of importDataFiles) {
      console.log(`File Name: ${file.name}`);
      console.log(`State: ${file.state}`);
      console.log(`Format: ${file.format}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Import job not found: project_id=${projectId}, location=${locationId}, import_job_id=${importJobId}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied: project_id=${projectId}, location=${locationId}, import_job_id=${importJobId}`);
    } else if (err.code) {
      console.error(`error: API error (${err.code}) for project_id=${projectId}, location=${locationId}, import_job_id=${importJobId}: ${err.message}`);
    } else {
      console.error(`error: Unexpected error for project_id=${projectId}, location=${locationId}, import_job_id=${importJobId}: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { listImportDataFiles };
// [END migrationcenter_v1_migrationcenter_importdatafiles_list]