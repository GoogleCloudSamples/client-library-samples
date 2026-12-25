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

// [START dialogflow_v3beta1_sessions_server_streaming_detect_intent]

const {SessionsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new SessionsClient();

/**
 * Performs server-side streaming intent detection on a conversation session.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location where the Dialogflow CX agent is located.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent. This is a server-generated ID; obtain it from an existing agent.
 * @param {string} sessionId - A caller-chosen unique identifier for the conversation session (up to 36 characters).
 */
async function serverStreamingDetectIntent(projectId, locationId, agentId, sessionId) {
  try {
    const session = `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}`;
    const queryInput = {
      text: {
        text: 'hello',
      },
      languageCode: 'en',
    };

    // Regional endpoints require explicit client configuration.
    const sessionsClient =
      locationId && locationId !== 'global'
        ? new SessionsClient({apiEndpoint: `${locationId}-dialogflow.googleapis.com`})
        : client;

    const stream = sessionsClient.serverStreamingDetectIntent({
      session,
      queryInput,
    });

    for await (const response of stream) {
      console.log(`Response received for session: ${session}`);
      const queryResult =
        response.queryResult || response.detectIntentResponse?.queryResult;
      if (queryResult) {
        const responseText = queryResult.responseMessages
          ?.filter(msg => msg.text?.text)
          .flatMap(msg => msg.text.text)
          .join(' ');
        if (responseText) {
          console.log(`Agent response: ${responseText}`);
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ServerStreamingDetectIntent request failed for agent ${agentId} in session ${sessionId} for project ${projectId} in location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_sessions_server_streaming_detect_intent]

module.exports = { serverStreamingDetectIntent };