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

// [START websecurityscanner_v1_websecurityscanner_scanconfig_create]
'use strict';

const {WebSecurityScannerClient} = require('@google-cloud/web-security-scanner');
const {status} = require('@grpc/grpc-js');

const client = new WebSecurityScannerClient();

/**
 * Creates a scan configuration in Google Cloud Web Security Scanner.
 *
 * @param {string} projectId - The Google Cloud project ID to host the scan configuration.
 * @param {string} startingUrl - The starting URL pointing to a static IP reserved in the project.
 */
async function createScanConfig(projectId, startingUrl) {
  try {
    const parent = `projects/${projectId}`;
    const scanConfig = {
      displayName: 'Example Scan Config',
      startingUrls: [startingUrl],
    };

    const [response] = await client.createScanConfig({
      parent,
      scanConfig,
    });

    console.log(`Created scan configuration: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Starting URLs: ${(response.startingUrls || []).join(', ')}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: scan configuration already exists (projectId=${projectId}, startingUrl=${startingUrl}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid scan configuration argument (projectId=${projectId}, startingUrl=${startingUrl}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied creating scan configuration (projectId=${projectId}, startingUrl=${startingUrl}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: failed precondition creating scan configuration (projectId=${projectId}, startingUrl=${startingUrl}): ${err.message}`);
    } else {
      console.error(`error: failed to create scan configuration (projectId=${projectId}, startingUrl=${startingUrl}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createScanConfig };
// [END websecurityscanner_v1_websecurityscanner_scanconfig_create]