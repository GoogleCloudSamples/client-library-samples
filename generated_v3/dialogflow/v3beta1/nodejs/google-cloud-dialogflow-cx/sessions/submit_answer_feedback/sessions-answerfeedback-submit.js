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

// [START dialogflow_v3beta1_sessions_submit_answer_feedback]
'use strict';

const {SessionsClient} = require('@google-cloud/dialogflow-cx').v3beta1;

/**
 * Submits answer feedback for a Dialogflow CX session response.
 *
 * @param {string} responseId - ID of the response to update feedback for, matching DetectIntentResponse.response_id.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us-central1').
 * @param {string} agentId - The ID of the Dialogflow CX agent.
 * @param {string} sessionId - The caller-chosen session ID, up to 36 characters.
 */
async function submitAnswerFeedback(responseId, projectId, locationId, agentId, sessionId) {
  const client = new SessionsClient(
    locationId === 'global' ? {} : {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
  );

  try {
    const answerFeedback = {
      rating: 'THUMBS_UP',
    };
    const session = `projects/${projectId}/locations/${locationId}/agents/${agentId}/sessions/${sessionId}`;
    const updateMask = {
      paths: ['rating'],
    };

    const request = {
      session,
      responseId,
      answerFeedback,
      updateMask,
    };

    const [response] = await client.submitAnswerFeedback(request);

    console.log(`Response ID: ${responseId}`);
    console.log(`Rating: ${response.rating}`);
  } catch (err) {
    console.error(
      `error: submitAnswerFeedback failed for project ${projectId}, location ${locationId}, agent ${agentId}, session ${sessionId}, response ${responseId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { submitAnswerFeedback };
// [END dialogflow_v3beta1_sessions_submit_answer_feedback]