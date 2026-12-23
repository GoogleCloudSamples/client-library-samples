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

'use strict';

// [START dialogflow_v3_webhooks_webhook_delete]

const {WebhooksClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Delete a webhook in a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} webhookId - The server-generated ID of the webhook to delete.
 */
async function deleteWebhook(projectId, locationId, agentId, webhookId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new WebhooksClient(clientOptions);

  const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/webhooks/${webhookId}`;

  try {
    await client.deleteWebhook({name});
    console.log(`Deleted webhook: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteWebhook request failed for webhook ${webhookId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_webhooks_webhook_delete]

module.exports = {deleteWebhook};