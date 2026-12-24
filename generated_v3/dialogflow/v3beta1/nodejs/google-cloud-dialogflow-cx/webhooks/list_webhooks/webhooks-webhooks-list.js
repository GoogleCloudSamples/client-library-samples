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

// [START dialogflow_v3beta1_webhooks_webhooks_list]
'use strict';

const {WebhooksClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * List webhooks for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 */
async function listWebhooks(projectId, locationId, agentId) {
  const client = new WebhooksClient(
    locationId === 'global'
      ? {}
      : {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
  );

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const request = {
      parent,
    };

    const [webhooks] = await client.listWebhooks(request);
    for (const webhook of webhooks) {
      console.log(`Webhook name: ${webhook.name}`);
      console.log(`Display name: ${webhook.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else {
      console.error(`error: failed to list webhooks (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listWebhooks };
// [END dialogflow_v3beta1_webhooks_webhooks_list]