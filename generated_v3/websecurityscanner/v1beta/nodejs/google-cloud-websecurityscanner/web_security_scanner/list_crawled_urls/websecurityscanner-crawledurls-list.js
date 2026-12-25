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

// [START websecurityscanner_v1beta_websecurityscanner_crawledurls_list]

const {WebSecurityScannerClient} = require('@google-cloud/web-security-scanner');
const {status} = require('@grpc/grpc-js');

const client = new WebSecurityScannerClient();

/**
 * Lists crawled URLs for a scan run.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} scanConfigId - The server-generated ID of the ScanConfig.
 * @param {string} scanRunId - The server-generated ID of the ScanRun.
 */
async function listCrawledUrls(projectId, scanConfigId, scanRunId) {
  try {
    const parent = `projects/${projectId}/scanConfigs/${scanConfigId}/scanRuns/${scanRunId}`;
    const [crawledUrls] = await client.listCrawledUrls({ parent });

    if (crawledUrls.length === 0) {
      console.log('No crawled URLs found.');
      return;
    }

    for (const crawledUrl of crawledUrls) {
      console.log(`Crawled URL: ${crawledUrl.url}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListCrawledUrls request failed for scan run ${scanRunId} under scan config ${scanConfigId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END websecurityscanner_v1beta_websecurityscanner_crawledurls_list]

module.exports = { listCrawledUrls };