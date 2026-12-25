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

// [START ces_v1_agentservice_toolset_get]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');

const client = new AgentServiceClient({fallback: true});

/**
 * Retrieves an existing toolset from a Customer Engagement Suite application.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region/location ID where the app is located.
 * @param {string} appId - The ID of the parent CES application.
 * @param {string} toolsetId - The ID of the toolset to retrieve.
 */
async function getToolset(projectId, locationId, appId, toolsetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/toolsets/${toolsetId}`;
    const [response] = await client.getToolset({name});

    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds !== undefined) {
      const createdAt = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    if (response.etag) {
      console.log(`ETag: ${response.etag}`);
    }
  } catch (err) {
    console.error(
      `error: failed to retrieve toolset (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolsetId=${toolsetId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getToolset };
// [END ces_v1_agentservice_toolset_get]