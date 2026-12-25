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

// [START dialogflow_v3_webhooks_webhook_update]
'use strict';

const {WebhooksClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Use the updateWebhook method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location/region of the Dialogflow CX agent (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} webhookId - The server-generated ID of the webhook to update.
 */
async function updateWebhook(projectId, locationId, agentId, webhookId) {
  const clientOptions = locationId && locationId !== 'global'
    ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
    : {};
  const client = new WebhooksClient(clientOptions);
  try {
    const webhook = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/webhooks/${webhookId}`,
      displayName: 'example-updated-webhook',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updateWebhook({
      webhook,
      updateMask,
    });

    console.log(`Updated webhook: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Webhook not found: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else {
      console.error(`Failed to update webhook: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateWebhook };
// [END dialogflow_v3_webhooks_webhook_update]