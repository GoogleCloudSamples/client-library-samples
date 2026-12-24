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

// [START websecurityscanner_v1alpha_websecurityscanner_stop_scan_run]
'use strict';

const {WebSecurityScannerClient} = require('@google-cloud/web-security-scanner').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new WebSecurityScannerClient();

/**
 * Stops an active Web Security Scanner scan run.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} scanConfigId - The server-generated ID of the ScanConfig, obtained from a ListScanConfigs or CreateScanConfig response (for example, 'example-scanconfig-id').
 * @param {string} scanRunId - The server-generated ID of the ScanRun to stop, obtained from a StartScanRun or ListScanRuns response (for example, 'example-scanrun-id').
 */
async function stopScanRun(projectId, scanConfigId, scanRunId) {
  try {
    const name = `projects/${projectId}/scanConfigs/${scanConfigId}/scanRuns/${scanRunId}`;
    const request = {
      name,
    };

    const [scanRun] = await client.stopScanRun(request);

    console.log(`Stopped scan run: ${scanRun.name}`);
    console.log(`Execution state: ${scanRun.executionState}`);
    console.log(`Result state: ${scanRun.resultState}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: ScanRun not found (projectId=${projectId}, scanConfigId=${scanConfigId}, scanRunId=${scanRunId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: ScanRun cannot be stopped in current state (projectId=${projectId}, scanConfigId=${scanConfigId}, scanRunId=${scanRunId}): ${err.message}`);
    } else {
      console.error(`error: StopScanRun failed with code ${err.code} (projectId=${projectId}, scanConfigId=${scanConfigId}, scanRunId=${scanRunId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { stopScanRun };
// [END websecurityscanner_v1alpha_websecurityscanner_stop_scan_run]