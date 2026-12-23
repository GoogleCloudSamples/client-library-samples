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

// [START ces_v1beta_agentservice_app_update]
'use strict';

const {v1beta} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AgentServiceClient();

/**
 * Updates the description of an existing app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID where the app is located.
 * @param {string} appId - The ID of the existing app to update.
 */
async function updateApp(projectId, locationId, appId) {
  try {
    const app = {
      name: `projects/${projectId}/locations/${locationId}/apps/${appId}`,
      description: 'Updated application description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [response] = await client.updateApp({
      app,
      updateMask,
    });

    console.log(`Updated app: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: App resource not found (projectId=${projectId}, locationId=${locationId}, appId=${appId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, appId=${appId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update app (projectId=${projectId}, locationId=${locationId}, appId=${appId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateApp };
// [END ces_v1beta_agentservice_app_update]