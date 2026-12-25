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

// [START ces_v1_agentservice_changelogs_list]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient({fallback: 'rest'});

/**
 * Lists changelogs for a Customer Engagement Suite (CES) app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} appId - The ID of the CES app.
 */
async function listChangelogs(projectId, locationId, appId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const request = {
      parent,
    };

    const [changelogs] = await client.listChangelogs(request);
    for (const changelog of changelogs) {
      console.log(`Resource ID: ${changelog.name}`);
      if (changelog.displayName) {
        console.log(`Display Name: ${changelog.displayName}`);
      }
      if (changelog.createTime) {
        const createDate = typeof changelog.createTime === 'string'
          ? changelog.createTime
          : new Date(Number(changelog.createTime.seconds || 0) * 1000).toISOString();
        console.log(`Creation Date: ${createDate}`);
      }
      if (changelog.action) {
        console.log(`Action: ${changelog.action}`);
      }
      if (changelog.author) {
        console.log(`Author: ${changelog.author}`);
      }
      if (changelog.resourceType) {
        console.log(`Resource Type: ${changelog.resourceType}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for project=${projectId}, location=${locationId}, app=${appId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, location=${locationId}, app=${appId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for project=${projectId}, location=${locationId}, app=${appId}: ${err.message}`);
    } else {
      console.error(`error: Failed to list changelogs for project=${projectId}, location=${locationId}, app=${appId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listChangelogs };
// [END ces_v1_agentservice_changelogs_list]