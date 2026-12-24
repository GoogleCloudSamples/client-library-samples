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

// [START dialogflow_v3beta1_webhooks_webhook_update]

const {WebhooksClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new WebhooksClient();

/**
 * Use the updateWebhook method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID or 'global'.
 * @param {string} agentId - The server-generated unique identifier of the Dialogflow CX agent.
 * @param {string} webhookId - The server-generated unique identifier of the webhook to update.
 */
async function updateWebhook(projectId, locationId, agentId, webhookId) {
  try {
    const webhook = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/webhooks/${webhookId}`,
      displayName: 'updated-service-webhook',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const webhooksClient =
      locationId === 'global'
        ? client
        : new WebhooksClient({
            apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
          });

    const [response] = await webhooksClient.updateWebhook({
      webhook,
      updateMask,
    });

    console.log(`Updated webhook: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateWebhook failed for webhook ${webhookId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_webhooks_webhook_update]

module.exports = { updateWebhook };