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

// [START dialogflow_v3_sessions_match_intent]
'use strict';

const {SessionsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Matches an intent for a Dialogflow CX session.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The ID of the Dialogflow CX agent (for example, '12345678-1234-1234-1234-1234567890ab'). Read from an existing agent.
 * @param {string} sessionId - The ID of the session (for example, 'example-session-id'). Caller-chosen identifier, up to 36 characters.
 */
async function matchIntent(projectId, locationId, agentId, sessionId) {
  const client = new SessionsClient({
    servicePath: locationId === 'global' ? 'dialogflow.googleapis.com' : `${locationId}-dialogflow.googleapis.com`,
  });

  try {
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

    console.log(`Matched ${response.matches ? response.matches.length : 0} intent(s).`);
    if (response.matches && response.matches.length > 0) {
      for (const match of response.matches) {
        const intentName = match.intent ? match.intent.displayName : 'No intent';
        const confidence = match.confidence ?? match.score ?? 0;
        console.log(`Intent: ${intentName}, Confidence: ${confidence}`);
      }
    }
  } catch (err) {
    console.error(
      `error: matchIntent failed for project=${projectId}, location=${locationId}, agent=${agentId}, session=${sessionId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { matchIntent };
// [END dialogflow_v3_sessions_match_intent]