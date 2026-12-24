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

// [START dialogflow_v3beta1_intents_intents_list]
'use strict';

const {IntentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new IntentsClient();

/**
 * Lists intents in a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 */
async function listIntents(projectId, locationId, agentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    // Regional endpoints are required when accessing agents outside the global region
    const intentsClient =
      locationId && locationId !== 'global'
        ? new IntentsClient({
            apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
          })
        : client;

    const request = {
      parent,
    };

    const [intents] = await intentsClient.listIntents(request);
    console.log(`Retrieved ${intents.length} intent(s):`);
    for (const intent of intents) {
      console.log(`- Display Name: ${intent.displayName}`);
      console.log(`  Resource Name: ${intent.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`);
    } else {
      console.error(`error: failed to list intents (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { listIntents };
// [END dialogflow_v3beta1_intents_intents_list]