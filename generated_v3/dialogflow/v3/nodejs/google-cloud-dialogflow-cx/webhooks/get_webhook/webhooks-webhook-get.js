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

// [START dialogflow_v3_webhooks_webhook_get]
'use strict';

const {WebhooksClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a Dialogflow CX webhook.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - ID of the Agent (for example, 'example-agent-id')
 * @param {string} webhookId - ID of the Webhook (for example, 'example-webhook-id')
 */
async function getWebhook(projectId, locationId, agentId, webhookId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new WebhooksClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/webhooks/${webhookId}`;

    const request = {
      name,
    };

    const [webhook] = await client.getWebhook(request);

    console.log(`Webhook name: ${webhook.name}`);
    console.log(`Webhook display name: ${webhook.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Webhook not found (project=${projectId}, location=${locationId}, agent=${agentId}, webhook=${webhookId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied retrieving webhook (project=${projectId}, location=${locationId}, agent=${agentId}, webhook=${webhookId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to retrieve webhook (project=${projectId}, location=${locationId}, agent=${agentId}, webhook=${webhookId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getWebhook };
// [END dialogflow_v3_webhooks_webhook_get]