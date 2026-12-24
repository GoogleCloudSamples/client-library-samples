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

// [START dialogflow_v3beta1_intents_export_intents]
'use strict';

const {IntentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Exports intents from a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - Server-generated ID of the Dialogflow CX agent.
 * @param {string} intentId - Server-generated ID of the intent to export.
 */
async function exportIntents(projectId, locationId, agentId, intentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new IntentsClient(clientOptions);

  try {
    const intents = [
      `projects/${projectId}/locations/${locationId}/agents/${agentId}/intents/${intentId}`,
    ];
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const intentsContentInline = true;

    const request = {
      parent,
      intents,
      intentsContentInline,
    };

    // ExportIntents is a long-running operation; wait for completion.
    const [operation] = await client.exportIntents(request);
    const [response] = await operation.promise();

    console.log('Exported intents successfully.');
    if (response.intentsContent) {
      console.log('Inline intent content export completed.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (project=${projectId}, location=${locationId}, agent=${agentId}, intent=${intentId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (project=${projectId}, location=${locationId}, agent=${agentId}, intent=${intentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, agent=${agentId}, intent=${intentId}): ${err.message}`);
    } else {
      console.error(`error: API operation failed (project=${projectId}, location=${locationId}, agent=${agentId}, intent=${intentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { exportIntents };
// [END dialogflow_v3beta1_intents_export_intents]