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

// [START vmmigration_v1_vmmigration_imageimportjob_get]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Use the getImageImportJob method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} imageImportId - The client-assigned identifier of the parent image import.
 * @param {string} imageImportJobId - The server-generated identifier of the image import job to retrieve, obtained from a list image import jobs call or recent jobs list.
 */
async function getImageImportJob(projectId, locationId, imageImportId, imageImportJobId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/imageImports/${imageImportId}/imageImportJobs/${imageImportJobId}`;

    const [imageImportJob] = await client.getImageImportJob({name});

    console.log(`Retrieved image import job: ${imageImportJob.name}`);
    console.log(`State: ${imageImportJob.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: getImageImportJob request failed for image import job ${imageImportJobId} under image import ${imageImportId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vmmigration_v1_vmmigration_imageimportjob_get]

module.exports = { getImageImportJob };