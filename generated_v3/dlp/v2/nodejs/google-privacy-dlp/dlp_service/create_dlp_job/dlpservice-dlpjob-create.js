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

// [START dlp_v2_dlpservice_dlpjob_create]

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Use the createDlpJob method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} gcsInputUri - The Cloud Storage URI of the file to inspect, in the format 'gs://bucket-name/object-name'.
 */
async function createDlpJob(projectId, gcsInputUri) {
  try {
    const parent = `projects/${projectId}`;

    // Configure Cloud Storage source details
    const storageConfig = {
      cloudStorageOptions: {
        fileSet: {
          url: gcsInputUri,
        },
      },
    };

    // Configure finding types and detection settings
    const inspectConfig = {
      infoTypes: [{name: 'EMAIL_ADDRESS'}, {name: 'PERSON_NAME'}],
      includeQuote: true,
    };

    const inspectJob = {
      storageConfig,
      inspectConfig,
    };

    const request = {
      parent,
      inspectJob,
    };

    const [job] = await client.createDlpJob(request);
    console.log(`Job created successfully: ${job.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check the required permissions for the project and storage bucket: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateDlpJob request failed for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dlp_v2_dlpservice_dlpjob_create]

module.exports = { createDlpJob };