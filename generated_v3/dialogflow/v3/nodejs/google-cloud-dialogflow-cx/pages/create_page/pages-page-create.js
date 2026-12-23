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

// [START dialogflow_v3_pages_page_create]
'use strict';

const {PagesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a Dialogflow CX page in the specified flow.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} flowId - The ID of the flow to create the page in (for example, '00000000-0000-0000-0000-000000000000' for the default start flow, or a server-generated flow ID).
 */
async function createPage(projectId, locationId, agentId, flowId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new PagesClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;
    const page = {
      displayName: 'example-page',
    };

    const request = {
      parent,
      page,
    };

    const [response] = await client.createPage(request);
    console.log(`Created page: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: page already exists in project=${projectId} location=${locationId} agent=${agentId} flow=${flowId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: parent flow not found in project=${projectId} location=${locationId} agent=${agentId} flow=${flowId}: ${err.message}`);
    } else {
      console.error(`error: failed to create page in project=${projectId} location=${locationId} agent=${agentId} flow=${flowId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createPage };
// [END dialogflow_v3_pages_page_create]