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

// [START dialogflow_v3beta1_pages_page_create]

const {PagesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a page in a Dialogflow CX flow.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated unique identifier of the Dialogflow CX agent.
 * @param {string} flowId - The server-generated unique identifier of the flow where the page is created.
 */
async function createPage(projectId, locationId, agentId, flowId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new PagesClient(clientOptions);

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;

    const fulfillmentMessage = {
      text: {
        text: ['Check order status.'],
      },
    };

    const page = {
      displayName: 'order_status_page',
      entryFulfillment: {
        messages: [fulfillmentMessage],
      },
    };

    const request = {
      parent,
      page,
    };

    const [response] = await client.createPage(request);

    console.log(`Created page: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the resource does not already exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreatePage request failed for flow ${flowId} in agent ${agentId} under project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_pages_page_create]

module.exports = { createPage };