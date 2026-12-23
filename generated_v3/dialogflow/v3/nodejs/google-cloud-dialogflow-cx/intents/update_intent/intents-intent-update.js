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

// [START dialogflow_v3_intents_intent_update]

const {IntentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates an existing Dialogflow CX intent.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Region or location ID where the agent resides.
 * @param {string} agentId - Server-generated ID of the agent.
 * @param {string} intentId - Server-generated ID of the intent.
 */
async function updateIntent(projectId, locationId, agentId, intentId) {
  try {
    const client = new IntentsClient({
      apiEndpoint:
        locationId === 'global'
          ? 'dialogflow.googleapis.com'
          : `${locationId}-dialogflow.googleapis.com`,
    });

    const intent = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/intents/${intentId}`,
      description: 'Updated description for the intent.',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [response] = await client.updateIntent({
      intent,
      updateMask,
    });

    console.log(`Updated intent: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateIntent request failed for intent ${intentId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_intents_intent_update]

module.exports = { updateIntent };