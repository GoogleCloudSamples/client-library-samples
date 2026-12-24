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

// [START vmmigration_v1_vmmigration_imageimportjobs_list]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Lists image import jobs for an image import resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) ID.
 * @param {string} imageImportId - The identifier of the parent ImageImport resource.
 */
async function listImageImportJobs(projectId, locationId, imageImportId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/imageImports/${imageImportId}`;

    const request = {
      parent,
    };

    const [imageImportJobs] = await client.listImageImportJobs(request);

    if (!imageImportJobs || imageImportJobs.length === 0) {
      console.log(`No image import jobs found for image import ${imageImportId}.`);
      return;
    }

    for (const job of imageImportJobs) {
      console.log(`Image import job: ${job.name}`);
      console.log(`State: ${job.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListImageImportJobs request failed for image import ${imageImportId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vmmigration_v1_vmmigration_imageimportjobs_list]

module.exports = {listImageImportJobs};