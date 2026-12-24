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

// [START dialogflow_v3_sessions_streaming_detect_intent]
'use strict';

const {SessionsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new SessionsClient();

/**
 * Streams a text query to a Dialogflow CX session and prints the detected intent and response messages.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location/region of the Dialogflow CX agent (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} sessionId - The caller-chosen unique identifier of the session, up to 36 characters.
 */
async function streamingDetectIntent(projectId, locationId, agentId, sessionId) {
  try {
    // Dialogflow CX regional endpoints require the regional API host
    const sessionClient =
      locationId === 'global'
        ? client
        : new SessionsClient({
            apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
          });

    const session = sessionClient.projectLocationAgentSessionPath(
      projectId,
      locationId,
      agentId,
      sessionId
    );

    const queryInput = {
      text: {
        text: 'hello',
      },
      languageCode: 'en',
    };

    await new Promise((resolve, reject) => {
      const stream = sessionClient.streamingDetectIntent();

      stream.on('data', response => {
        if (response.detectIntentResponse) {
          const queryResult = response.detectIntentResponse.queryResult;
          const intentName = queryResult?.intent?.displayName || 'None';
          console.log(`Detected intent: ${intentName}`);

          const messages = queryResult?.responseMessages || [];
          for (const message of messages) {
            if (message.text?.text) {
              console.log(`Agent response: ${message.text.text.join(' ')}`);
            }
          }
        }
      });

      stream.on('error', err => {
        reject(err);
      });

      stream.on('end', () => {
        resolve();
      });

      // Send the initial request containing session path and input query
      stream.write({
        session,
        queryInput,
      });

      stream.end();
    });
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument for project=${projectId} location=${locationId} agent=${agentId} session=${sessionId}: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: resource not found for project=${projectId} location=${locationId} agent=${agentId} session=${sessionId}: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied for project=${projectId} location=${locationId} agent=${agentId} session=${sessionId}: ${err.message}`
      );
    } else {
      console.error(
        `error: streaming request failed for project=${projectId} location=${locationId} agent=${agentId} session=${sessionId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { streamingDetectIntent };
// [END dialogflow_v3_sessions_streaming_detect_intent]