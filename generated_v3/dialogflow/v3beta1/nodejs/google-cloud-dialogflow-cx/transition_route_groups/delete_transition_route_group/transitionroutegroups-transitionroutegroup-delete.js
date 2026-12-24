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

// [START dialogflow_v3beta1_transitionroutegroups_transitionroutegroup_delete]

const {TransitionRouteGroupsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a transition route group in Dialogflow CX.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} flowId - The server-generated ID of the flow.
 * @param {string} transitionRouteGroupId - The server-generated ID of the transition route group to delete.
 */
async function deleteTransitionRouteGroup(projectId, locationId, agentId, flowId, transitionRouteGroupId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new TransitionRouteGroupsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/transitionRouteGroups/${transitionRouteGroupId}`;

    const request = {
      name,
    };

    await client.deleteTransitionRouteGroup(request);
    console.log(`Deleted transition route group: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(`Error: deleteTransitionRouteGroup request failed for transition route group ${transitionRouteGroupId} in flow ${flowId}, agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`);
    }
  }
}

// [END dialogflow_v3beta1_transitionroutegroups_transitionroutegroup_delete]

module.exports = { deleteTransitionRouteGroup };