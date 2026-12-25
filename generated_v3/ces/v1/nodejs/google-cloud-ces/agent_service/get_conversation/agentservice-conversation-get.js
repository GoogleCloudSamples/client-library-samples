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

// [START ces_v1_agentservice_conversation_get]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient({fallback: true});

/**
 * Use the getConversation method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} appId - The ID of the CES app containing the conversation.
 * @param {string} conversationId - The server-generated ID of the conversation to retrieve. Read it from an existing conversation (for example, from a ListConversations response).
 */
async function getConversation(projectId, locationId, appId, conversationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/conversations/${conversationId}`;

    const [conversation] = await client.getConversation({
      name,
    });

    console.log(`Retrieved conversation: ${conversation.name}`);
    return conversation;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Conversation not found (project=${projectId}, location=${locationId}, app=${appId}, conversation=${conversationId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (project=${projectId}, location=${locationId}, app=${appId}, conversation=${conversationId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to retrieve conversation (project=${projectId}, location=${locationId}, app=${appId}, conversation=${conversationId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getConversation };
// [END ces_v1_agentservice_conversation_get]