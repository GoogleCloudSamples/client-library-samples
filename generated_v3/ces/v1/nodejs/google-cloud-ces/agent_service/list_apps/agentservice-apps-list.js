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

// [START ces_v1_agentservice_apps_list]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');

const client = new AgentServiceClient({fallback: 'rest'});

/**
 * Lists Customer Engagement Suite apps in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 */
async function listApps(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [apps] = await client.listApps(request);
    for (const app of apps) {
      console.log(`App Name: ${app.name}`);
      console.log(`Display Name: ${app.displayName}`);
    }
  } catch (err) {
    console.error(`error: failed to list CES apps (projectId=${projectId}, locationId=${locationId}, code=${err.code}): ${err.message}`);
    throw err;
  }
}

module.exports = { listApps };
// [END ces_v1_agentservice_apps_list]