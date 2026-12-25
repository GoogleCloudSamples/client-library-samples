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

// [START ces_v1_agentservice_appversion_get]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a CES AppVersion by project, location, app, and version ID.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} appId - The ID of the parent App (caller-chosen or server-generated).
 * @param {string} versionId - The ID of the AppVersion (caller-chosen or server-generated).
 */
async function getAppVersion(projectId, locationId, appId, versionId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `ces.${locationId}.rep.googleapis.com`;
  }
  const client = new AgentServiceClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/versions/${versionId}`;

    const request = {
      name,
    };

    const [appVersion] = await client.getAppVersion(request);

    console.log(`Retrieved App Version: ${appVersion.name}`);
    if (appVersion.displayName) {
      console.log(`Display Name: ${appVersion.displayName}`);
    }
    return appVersion;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: App version not found (projectId=${projectId}, locationId=${locationId}, appId=${appId}, versionId=${versionId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while accessing app version (projectId=${projectId}, locationId=${locationId}, appId=${appId}, versionId=${versionId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve app version (projectId=${projectId}, locationId=${locationId}, appId=${appId}, versionId=${versionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getAppVersion };
// [END ces_v1_agentservice_appversion_get]