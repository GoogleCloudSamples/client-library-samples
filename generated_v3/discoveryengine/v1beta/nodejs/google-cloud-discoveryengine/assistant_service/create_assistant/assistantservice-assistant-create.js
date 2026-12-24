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

// [START discoveryengine_v1beta_assistantservice_assistant_create]
'use strict';

const {AssistantServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AssistantServiceClient();

/**
 * Creates an assistant in Google Cloud Discovery Engine.
 *
 * @param {string} assistantId - The caller-assigned ID to use for the Assistant (for example, 'example-assistant-id').
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} collectionId - The ID of the Collection (for example, 'default_collection').
 * @param {string} engineId - The ID of the parent Engine (for example, 'example-engine-id').
 */
async function createAssistant(assistantId, projectId, locationId, collectionId, engineId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/engines/${engineId}`;
    const assistant = {
      displayName: 'Example Assistant',
      description: 'Assistant configured for conversational search',
    };

    const request = {
      parent,
      assistant,
      assistantId,
    };

    const [response] = await client.createAssistant(request);
    console.log(`Created assistant: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: assistant already exists (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}, assistantId=${assistantId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: parent resource not found (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}, assistantId=${assistantId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}, assistantId=${assistantId}): ${err.message}`);
    } else {
      console.error(`error: failed to create assistant (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}, assistantId=${assistantId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createAssistant };
// [END discoveryengine_v1beta_assistantservice_assistant_create]