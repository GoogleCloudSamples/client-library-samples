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

// [START dialogflow_v3_agents_agent_create]

const {AgentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a Dialogflow CX agent in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location where the agent resides (such as 'global' or 'us-central1').
 */
async function createAgent(projectId, locationId) {
  const client = new AgentsClient({
    apiEndpoint:
      locationId === 'global'
        ? 'dialogflow.googleapis.com'
        : `${locationId}-dialogflow.googleapis.com`,
  });

  try {
    const agent = {
      displayName: 'demo-agent',
      defaultLanguageCode: 'en',
      timeZone: 'America/New_York',
    };
    const parent = `projects/${projectId}/locations/${locationId}`;

    const [response] = await client.createAgent({
      parent,
      agent,
    });

    console.log(`Created agent: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the agent display name is unique or inspect existing agents: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent project and location exist and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateAgent request failed for agent demo-agent in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_agents_agent_create]

module.exports = {createAgent};