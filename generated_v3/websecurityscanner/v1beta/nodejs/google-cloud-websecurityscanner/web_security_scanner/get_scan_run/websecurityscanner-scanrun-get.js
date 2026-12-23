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

// [START websecurityscanner_v1beta_websecurityscanner_scanrun_get]

const {WebSecurityScannerClient} = require('@google-cloud/web-security-scanner');
const {status} = require('@grpc/grpc-js');

const client = new WebSecurityScannerClient();

/**
 * Use the getScanRun method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} scanConfigId - The server-generated ID of the ScanConfig; obtain it from an existing ScanConfig resource or ListScanConfigs response.
 * @param {string} scanRunId - The server-generated ID of the ScanRun; obtain it from an existing ScanRun resource or ListScanRuns response.
 */
async function getScanRun(projectId, scanConfigId, scanRunId) {
  try {
    const name = `projects/${projectId}/scanConfigs/${scanConfigId}/scanRuns/${scanRunId}`;
    const [scanRun] = await client.getScanRun({name});

    console.log(`Scan run name: ${scanRun.name}`);
    console.log(`Execution state: ${scanRun.executionState}`);
    console.log(`Result state: ${scanRun.resultState}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the scan run exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetScanRun request failed for scan run ${scanRunId} under scan config ${scanConfigId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END websecurityscanner_v1beta_websecurityscanner_scanrun_get]

module.exports = { getScanRun };