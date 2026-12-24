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

// [START ces_v1beta_agentservice_conversations_list]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;

const client = new AgentServiceClient();

/**
 * Lists conversations for a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} appId - The identifier of the CES App.
 */
async function listConversations(projectId, locationId, appId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;

    const request = {
      parent,
    };

    const [conversations] = await client.listConversations(request);
    console.log(`Retrieved ${conversations.length} conversation(s).`);
    for (const conversation of conversations) {
      console.log(`Conversation: ${conversation.name}`);
      if (conversation.startTime && conversation.startTime.seconds) {
        const startDate = new Date(Number(conversation.startTime.seconds) * 1000).toISOString();
        console.log(`  Start Time: ${startDate}`);
      }
      if (conversation.turnCount !== undefined) {
        console.log(`  Turn Count: ${conversation.turnCount}`);
      }
    }
  } catch (err) {
    console.error(
      `error: listConversations failed for project=${projectId} location=${locationId} app=${appId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listConversations };
// [END ces_v1beta_agentservice_conversations_list]