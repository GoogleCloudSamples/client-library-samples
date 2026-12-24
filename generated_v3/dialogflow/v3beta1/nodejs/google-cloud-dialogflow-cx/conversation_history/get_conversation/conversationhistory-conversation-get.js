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

// [START dialogflow_v3beta1_conversationhistory_conversation_get]
'use strict';

const {ConversationHistoryClient} =
  require('@google-cloud/dialogflow-cx').v3beta1;

/**
 * Retrieves the specified conversation from Dialogflow CX.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} conversationId - The unique identifier of the conversation.
 */
async function getConversation(projectId, locationId, agentId, conversationId) {
  const clientOptions =
    locationId === 'global'
      ? {}
      : {apiEndpoint: `${locationId}-dialogflow.googleapis.com`};
  const client = new ConversationHistoryClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/conversations/${conversationId}`;

    const request = {
      name,
    };

    const [conversation] = await client.getConversation(request);

    console.log(`Conversation name: ${conversation.name}`);
    console.log(`Language code: ${conversation.languageCode}`);
    console.log(`Type: ${conversation.type}`);
  } catch (err) {
    console.error(
      `error: failed to retrieve conversation ${conversationId} in project ${projectId}, location ${locationId}, agent ${agentId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getConversation };
// [END dialogflow_v3beta1_conversationhistory_conversation_get]