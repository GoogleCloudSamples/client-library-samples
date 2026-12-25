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

// [START ces_v1beta_agentservice_appversion_get]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;

const client = new AgentServiceClient();

/**
 * Retrieves an app version using the AgentService client.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, us-central1).
 * @param {string} appId - The ID of the parent app.
 * @param {string} versionId - The ID of the app version to retrieve.
 */
async function getAppVersion(projectId, locationId, appId, versionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/versions/${versionId}`;

    const [appVersion] = await client.getAppVersion({
      name,
    });

    console.log(`Resource ID: ${appVersion.name}`);
    if (appVersion.displayName) {
      console.log(`Display Name: ${appVersion.displayName}`);
    }
    if (appVersion.createTime && appVersion.createTime.seconds) {
      const createDate = new Date(
        Number(appVersion.createTime.seconds) * 1000
      ).toISOString();
      console.log(`Creation Date: ${createDate}`);
    }
    if (appVersion.creator) {
      console.log(`Creator: ${appVersion.creator}`);
    }
  } catch (err) {
    console.error(
      `error: getAppVersion failed for project=${projectId} location=${locationId} app=${appId} version=${versionId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getAppVersion };
// [END ces_v1beta_agentservice_appversion_get]