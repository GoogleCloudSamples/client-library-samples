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

// [START dialogflow_v3beta1_intents_intent_create]
'use strict';

const {v3beta1} = require('@google-cloud/dialogflow-cx');

const {IntentsClient} = v3beta1;

/**
 * Creates an intent in a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or 'global' where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID (UUID) of the parent Dialogflow CX agent.
 */
async function createIntent(projectId, locationId, agentId) {
  const clientOptions =
    locationId === 'global'
      ? {}
      : {apiEndpoint: `${locationId}-dialogflow.googleapis.com`};
  const client = new IntentsClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const intent = {
      displayName: 'example-intent',
    };

    const request = {
      parent,
      intent,
    };

    const [response] = await client.createIntent(request);
    console.log(`Intent Name: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Is Fallback: ${response.isFallback}`);
    console.log(`Priority: ${response.priority}`);
  } catch (err) {
    console.error(
      `error: failed to create intent (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { createIntent };
// [END dialogflow_v3beta1_intents_intent_create]