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

// [START dialogflow_v3beta1_intents_import_intents]

const {IntentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Imports intents into a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 */
async function importIntents(projectId, locationId, agentId) {
  try {
    const clientOptions =
      locationId === 'global'
        ? {}
        : {apiEndpoint: `${locationId}-dialogflow.googleapis.com`};
    const client = new IntentsClient(clientOptions);

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const intentPayload = {
      intents: [
        {
          displayName: 'example-intent',
        },
      ],
    };
    const intentsContent = {
      content: Buffer.from(JSON.stringify(intentPayload), 'utf-8'),
    };

    const request = {
      parent,
      intentsContent,
      mergeOption: 'MERGE_OPTION_KEEP',
    };

    // ImportIntents initiates a long-running operation.
    const [operation] = await client.importIntents(request);
    const [response] = await operation.promise();

    console.log('Import intents operation completed successfully.');
    if (response.intents) {
      for (const intent of response.intents) {
        console.log(`Imported intent: ${intent}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the agent exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the intent format and request options are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: ImportIntents failed for agent ${agentId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_intents_import_intents]

module.exports = { importIntents };