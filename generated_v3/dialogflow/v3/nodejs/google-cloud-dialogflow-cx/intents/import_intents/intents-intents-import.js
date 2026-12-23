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

// [START dialogflow_v3_intents_import_intents]
'use strict';

const {IntentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new IntentsClient();

/**
 * Use the importIntents method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX Agent (for example, '00000000-0000-0000-0000-000000000000'). Read from an existing Agent.
 */
async function importIntents(projectId, locationId, agentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const intentsPayload = {
      intents: [
        {
          displayName: 'example-intent',
          trainingPhrases: [
            {
              parts: [{text: 'example training phrase'}],
              repeatCount: 1,
            },
          ],
        },
      ],
    };

    const intentsContent = {
      content: Buffer.from(JSON.stringify(intentsPayload)),
    };

    const request = {
      parent,
      intentsContent,
    };

    // Regional Dialogflow CX agents require location-specific API endpoints
    const intentsClient =
      locationId && locationId !== 'global'
        ? new IntentsClient({
            apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
          })
        : client;

    // ImportIntents returns a long-running operation
    const [operation] = await intentsClient.importIntents(request);
    const [response] = await operation.promise();

    console.log('Imported intents:');
    if (response.intents) {
      for (const intent of response.intents) {
        console.log(` - ${intent}`);
      }
    }
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId} location=${locationId} agent=${agentId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId} location=${locationId} agent=${agentId}: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: resource already exists for project=${projectId} location=${locationId} agent=${agentId}: ${err.message}`);
    } else {
      console.error(`error: failed to import intents for project=${projectId} location=${locationId} agent=${agentId}: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { importIntents };
// [END dialogflow_v3_intents_import_intents]