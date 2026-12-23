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

// [START ces_v1beta_agentservice_app_delete]
'use strict';

const {v1beta} = require('@google-cloud/ces');

const client = new v1beta.AgentServiceClient();

/**
 * Deletes a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the app is located.
 * @param {string} appId - The ID of the app to delete.
 */
async function deleteApp(projectId, locationId, appId) {
  const name = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
  try {
    const [operation] = await client.deleteApp({name});
    await operation.promise();
    console.log(`Deleted app: ${name}`);
  } catch (err) {
    console.error(`error: failed to delete app ${appId} in project ${projectId} location ${locationId}: ${err.message}`);
    throw err;
  }
}

module.exports = { deleteApp };
// [END ces_v1beta_agentservice_app_delete]