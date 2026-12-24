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

// [START dlp_v2_dlpservice_finish_dlp_job]

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Finishes an active hybrid Cloud DLP job.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location where the DLP job is running.
 * @param {string} dlpJobId - The identifier of the active DLP hybrid job to finish.
 */
async function finishDlpJob(projectId, locationId, dlpJobId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dlpJobs/${dlpJobId}`;

    // Finish the DLP job to initiate final analysis and reporting
    await client.finishDlpJob({name});

    console.log(`Successfully finished DLP job: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: FinishDlpJob request failed for job ${dlpJobId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END dlp_v2_dlpservice_finish_dlp_job]

module.exports = { finishDlpJob };