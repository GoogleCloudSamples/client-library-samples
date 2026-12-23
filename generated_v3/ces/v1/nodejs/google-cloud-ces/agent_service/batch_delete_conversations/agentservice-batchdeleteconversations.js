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

// [START ces_v1_agentservice_conversations_batchdelete]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');

const client = new AgentServiceClient();

/**
 * Batch deletes conversations in a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} appId - ID of the App (for example, 'example-app-id')
 * @param {string} conversationId - The server-generated ID of the conversation to delete.
 */
async function batchDeleteConversations(projectId, locationId, appId, conversationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const conversations = [
      `projects/${projectId}/locations/${locationId}/apps/${appId}/conversations/${conversationId}`,
    ];

    const [operation] = await client.batchDeleteConversations({
      parent,
      conversations,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    const deleted = response?.deletedConversations ?? [];
    const failed = response?.failedConversations ?? [];
    console.log(`Deleted conversations: ${deleted.length > 0 ? deleted.join(', ') : 'none'}`);
    console.log(`Unprocessed count: ${failed.length}`);
  } catch (err) {
    console.error(
      `error: failed to batch delete conversations for project=${projectId}, location=${locationId}, app=${appId}, conversation=${conversationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { batchDeleteConversations };
// [END ces_v1_agentservice_conversations_batchdelete]