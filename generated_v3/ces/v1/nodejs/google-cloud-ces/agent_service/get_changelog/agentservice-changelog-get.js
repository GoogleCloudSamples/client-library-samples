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

// [START ces_v1_agentservice_changelog_get]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient({fallback: true});

/**
 * Retrieves a changelog for a Customer Engagement Suite (CES) app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID where the app is deployed.
 * @param {string} appId - The ID of the CES app.
 * @param {string} changelogId - The server-generated ID of the changelog to retrieve.
 */
async function getChangelog(projectId, locationId, appId, changelogId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/changelogs/${changelogId}`;

    const request = {
      name,
    };

    const [changelog] = await client.getChangelog(request);

    console.log(`Retrieved changelog: ${changelog.name}`);
    if (changelog.displayName) {
      console.log(`Display Name: ${changelog.displayName}`);
    }
    if (changelog.createTime && changelog.createTime.seconds) {
      const createdAt = new Date(Number(changelog.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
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
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Changelog not found (project=${projectId}, location=${locationId}, app=${appId}, changelog=${changelogId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied retrieving changelog (project=${projectId}, location=${locationId}, app=${appId}, changelog=${changelogId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to retrieve changelog (project=${projectId}, location=${locationId}, app=${appId}, changelog=${changelogId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getChangelog };
// [END ces_v1_agentservice_changelog_get]