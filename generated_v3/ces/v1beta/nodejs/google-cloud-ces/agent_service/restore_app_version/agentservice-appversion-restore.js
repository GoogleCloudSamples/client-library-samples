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

// [START ces_v1beta_agentservice_restore_app_version]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;

const client = new AgentServiceClient();

/**
 * Restores a CES app version to overwrite the current draft app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} appId - The ID of the CES app.
 * @param {string} versionId - The ID of the app version to restore.
 */
async function restoreAppVersion(projectId, locationId, appId, versionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/versions/${versionId}`;

    const [operation] = await client.restoreAppVersion({name});
    await operation.promise();

    console.log(`Restored app version: ${name}`);
  } catch (err) {
    console.error(
      `error: Failed to restore app version (project_id=${projectId}, location=${locationId}, app_id=${appId}, version_id=${versionId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { restoreAppVersion };
// [END ces_v1beta_agentservice_restore_app_version]