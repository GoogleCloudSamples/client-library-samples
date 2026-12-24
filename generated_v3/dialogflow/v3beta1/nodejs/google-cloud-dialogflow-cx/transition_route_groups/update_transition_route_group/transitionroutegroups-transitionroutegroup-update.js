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

// [START dialogflow_v3beta1_transitionroutegroups_transitionroutegroup_update]

const {TransitionRouteGroupsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates a transition route group in Dialogflow CX.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dialogflow location ID, such as global or us-central1.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} flowId - The unique identifier of the flow owning the transition route group.
 * @param {string} transitionRouteGroupId - The unique identifier of the transition route group to update.
 */
async function updateTransitionRouteGroup(
  projectId,
  locationId,
  agentId,
  flowId,
  transitionRouteGroupId
) {
  const client = new TransitionRouteGroupsClient({
    apiEndpoint:
      locationId && locationId !== 'global'
        ? `${locationId}-dialogflow.googleapis.com`
        : 'dialogflow.googleapis.com',
  });

  try {
    const transitionRouteGroup = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/transitionRouteGroups/${transitionRouteGroupId}`,
      displayName: 'example-updated-group',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      transitionRouteGroup,
      updateMask,
    };

    const [response] = await client.updateTransitionRouteGroup(request);
    console.log(`Updated transition route group: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the resource does not conflict with an existing entry: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateTransitionRouteGroup request failed for transition route group ${transitionRouteGroupId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_transitionroutegroups_transitionroutegroup_update]

module.exports = { updateTransitionRouteGroup };