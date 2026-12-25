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

// [START dialogflow_v3_transitionroutegroups_transitionroutegroup_create]

const {TransitionRouteGroupsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new TransitionRouteGroupsClient();

/**
 * Use the createTransitionRouteGroup method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent. Read this from an existing agent resource.
 * @param {string} flowId - The server-generated ID of the flow. Read this from an existing flow resource or use the default start flow ID.
 */
async function createTransitionRouteGroup(projectId, locationId, agentId, flowId) {
  try {
    // Construct the parent path representing the flow resource.
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;

    // Define the transition route group with a display name.
    const transitionRouteGroup = {
      displayName: 'example-route-group',
    };

    // Regional endpoints require routing requests to the matching regional service host.
    const activeClient =
      locationId && locationId !== 'global'
        ? new TransitionRouteGroupsClient({
            apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
          })
        : client;

    const [response] = await activeClient.createTransitionRouteGroup({
      parent,
      transitionRouteGroup,
    });

    console.log(`Created transition route group: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the display name is unique or update the existing resource: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateTransitionRouteGroup request failed for flow ${flowId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_transitionroutegroups_transitionroutegroup_create]

module.exports = { createTransitionRouteGroup };