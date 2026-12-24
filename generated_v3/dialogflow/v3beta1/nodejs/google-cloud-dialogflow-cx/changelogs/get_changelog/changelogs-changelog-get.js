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

// [START dialogflow_v3beta1_changelogs_changelog_get]
'use strict';

const {ChangelogsClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a specified changelog entry for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} agentId - Server-generated unique identifier of the Dialogflow CX agent.
 * @param {string} changelogId - Server-generated unique identifier of the changelog entry.
 */
async function getChangelog(projectId, locationId, agentId, changelogId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new ChangelogsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/changelogs/${changelogId}`;

    const [changelog] = await client.getChangelog({name});

    console.log(`Changelog Name: ${changelog.name}`);
    console.log(`User Email: ${changelog.userEmail}`);
    console.log(`Type: ${changelog.type}`);
    console.log(`Action: ${changelog.action}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Changelog not found (project=${projectId}, location=${locationId}, agent=${agentId}, changelog=${changelogId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (project=${projectId}, location=${locationId}, agent=${agentId}, changelog=${changelogId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Error retrieving changelog (project=${projectId}, location=${locationId}, agent=${agentId}, changelog=${changelogId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getChangelog };
// [END dialogflow_v3beta1_changelogs_changelog_get]