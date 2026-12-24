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

// [START discoveryengine_v1beta_assistantservice_stream_assist]
'use strict';

const {AssistantServiceClient} = require('@google-cloud/discoveryengine').v1beta;

/**
 * Streams an assistant response for a user query.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} collectionId - ID of the Collection (for example, 'default_collection').
 * @param {string} engineId - ID of the Engine (for example, 'example-engine-id').
 * @param {string} assistantId - ID of the Assistant (for example, 'default_assistant').
 * @param {string} queryText - The query text to submit to the assistant (for example, 'What are the company policies on remote work?').
 */
async function streamAssist(projectId, locationId, collectionId, engineId, assistantId, queryText) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new AssistantServiceClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/engines/${engineId}/assistants/${assistantId}`;

    const request = {
      name,
      query: {
        text: queryText,
      },
    };

    await new Promise((resolve, reject) => {
      const stream = client.streamAssist(request);

      stream.on('data', response => {
        if (response.assistToken) {
          console.log(`Assist Token: ${response.assistToken}`);
        }
        if (response.answer && response.answer.state) {
          console.log(`Answer State: ${response.answer.state}`);
        }
        if (response.answer && Array.isArray(response.answer.replies)) {
          for (const reply of response.answer.replies) {
            const content = reply.groundedContent && reply.groundedContent.content;
            if (content && content.text) {
              console.log(`Reply: ${content.text}`);
            }
          }
        }
        if (response.sessionInfo && response.sessionInfo.session) {
          console.log(`Session: ${response.sessionInfo.session}`);
        }
      });

      stream.on('error', err => {
        reject(err);
      });

      stream.on('end', () => {
        console.log('Stream completed.');
        resolve();
      });
    });
  } catch (err) {
    console.error(
      `error: streamAssist failed for project=${projectId}, location=${locationId}, collection=${collectionId}, engine=${engineId}, assistant=${assistantId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { streamAssist };
// [END discoveryengine_v1beta_assistantservice_stream_assist]