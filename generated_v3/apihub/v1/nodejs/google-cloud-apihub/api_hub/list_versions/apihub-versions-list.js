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

// [START apihub_v1_apihub_versions_list]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');

const client = new ApiHubClient();

/**
 * Use the listVersions method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} apiId - The ID of the API whose versions are listed (for example, 'example-api'). Can be caller-chosen during creation or retrieved from an existing API resource.
 */
async function listVersions(projectId, locationId, apiId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apis/${apiId}`;
    const request = {
      parent,
    };

    const [versions] = await client.listVersions(request);
    console.log(`Retrieved ${versions.length} version(s):`);
    for (const version of versions) {
      console.log(`- Version: ${version.name}`);
      console.log(`  Display Name: ${version.displayName}`);
    }
  } catch (err) {
    console.error(
      `error: listVersions failed for projectId=${projectId}, locationId=${locationId}, apiId=${apiId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listVersions };
// [END apihub_v1_apihub_versions_list]