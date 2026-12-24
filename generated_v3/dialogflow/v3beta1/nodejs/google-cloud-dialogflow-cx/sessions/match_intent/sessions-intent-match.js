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

// [START dialogflow_v3beta1_sessions_match_intent]

const {SessionsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Matches an intent for a Dialogflow CX session.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} sessionId - The caller-chosen unique identifier of the session.
 */
async function matchIntent(projectId, locationId, agentId, sessionId) {
  try {
    const client = new SessionsClient({
      apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
    });

    const session = `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}`;
    const queryInput = {
      text: {
        text: 'hello',
      },
      languageCode: 'en',
    };

    const request = {
      session,
      queryInput,
    };

    const [response] = await client.matchIntent(request);

    const matches = response.matches || [];
    console.log(`Matched ${matches.length} intent(s).`);
    for (const match of matches) {
      const intentName = match.intent ? match.intent.displayName : 'None';
      console.log(`Intent: ${intentName}, Score: ${match.score}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: MatchIntent request failed for session ${sessionId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_sessions_match_intent]

module.exports = { matchIntent };