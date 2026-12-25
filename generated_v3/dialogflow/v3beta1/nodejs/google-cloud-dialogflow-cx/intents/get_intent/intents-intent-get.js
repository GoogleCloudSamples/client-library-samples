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

// [START dialogflow_v3beta1_intents_intent_get]
'use strict';

const {IntentsClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

const client = new IntentsClient();

/**
 * Retrieves the specified intent from a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} intentId - The server-generated ID of the Dialogflow CX intent.
 */
async function getIntent(projectId, locationId, agentId, intentId) {
  try {
    // Configure regional endpoint client if location is not global
    const intentsClient =
      locationId && locationId !== 'global'
        ? new IntentsClient({
            apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
          })
        : client;

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/intents/${intentId}`;

    const request = {
      name,
    };

    const [intent] = await intentsClient.getIntent(request);

    console.log(`Intent resource name: ${intent.name}`);
    console.log(`Intent display name: ${intent.displayName}`);
    console.log(`Is fallback: ${intent.isFallback}`);
    console.log(`Priority: ${intent.priority}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: intent not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, intentId=${intentId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, intentId=${intentId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, intentId=${intentId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to get intent (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, intentId=${intentId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getIntent };
// [END dialogflow_v3beta1_intents_intent_get]