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

// [START dialogflow_v3_sessions_server_streaming_detect_intent]
'use strict';

const {SessionsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Sends a text query to a Dialogflow CX session and streams intent detection responses.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated ID of the Agent (for example, '00000000-0000-0000-0000-000000000000'). Read this from an existing Dialogflow CX agent.
 * @param {string} sessionId - The caller-chosen ID of the session (for example, 'session-123' or a UUID). It can be a random number or string up to 36 characters.
 */
async function serverStreamingDetectIntent(projectId, locationId, agentId, sessionId) {
  const clientOptions = locationId && locationId !== 'global'
    ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
    : {};
  const client = new SessionsClient(clientOptions);

  try {
    const session = `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}`;
    const queryInput = {
      text: {
        text: 'Hello',
      },
      languageCode: 'en',
    };

    const request = {
      session,
      queryInput,
    };

    // Receive streaming responses from Dialogflow CX.
    const stream = client.serverStreamingDetectIntent(request);

    for await (const response of stream) {
      console.log(`Response ID: ${response.responseId}`);
      const responseText = (response.queryResult?.responseMessages || [])
        .flatMap(msg => msg.text?.text || [])
        .join(' ');
      console.log(`Agent response: ${responseText}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: session resource not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, sessionId=${sessionId}): ${err.message}`);
      throw err;
    }
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument provided (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, sessionId=${sessionId}): ${err.message}`);
      throw err;
    }
    if (err.code !== undefined) {
      console.error(`error: Google API error ${err.code} (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, sessionId=${sessionId}): ${err.message}`);
      throw err;
    }
    throw err;
  }
}

module.exports = { serverStreamingDetectIntent };
// [END dialogflow_v3_sessions_server_streaming_detect_intent]