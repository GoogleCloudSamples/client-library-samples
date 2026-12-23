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

// [START ces_v1beta_agentservice_appversions_list]
'use strict';

const {v1beta} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AgentServiceClient();

/**
 * Lists the versions for a customer engagement suite application.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the CES app (for example, 'us' or 'global').
 * @param {string} appId - The ID of the CES App whose versions to list.
 */
async function listAppVersions(projectId, locationId, appId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const request = {
      parent,
    };

    const [versions] = await client.listAppVersions(request);
    for (const version of versions) {
      console.log(`Version name: ${version.name}`);
      if (version.displayName) {
        console.log(`Display name: ${version.displayName}`);
      }
      if (version.createTime && version.createTime.seconds) {
        console.log(`Create time: ${new Date(Number(version.createTime.seconds) * 1000).toISOString()}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId}, location=${locationId}, app=${appId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId}, location=${locationId}, app=${appId}: ${err.message}`);
    } else {
      console.error(`error: listAppVersions failed for project=${projectId}, location=${locationId}, app=${appId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listAppVersions };
// [END ces_v1beta_agentservice_appversions_list]