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

// [START dialogflow_v3_transitionroutegroups_transitionroutegroup_update]
'use strict';

const {TransitionRouteGroupsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Update a Dialogflow CX transition route group's display name.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The region or location ID of the Dialogflow CX agent (for example, 'global' or 'us-central1').
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} flowId - The unique identifier of the flow containing the transition route group.
 * @param {string} transitionRouteGroupId - The unique identifier of the transition route group to update.
 */
async function updateTransitionRouteGroup(projectId, locationId, agentId, flowId, transitionRouteGroupId) {
  const clientOptions = locationId && locationId !== 'global'
    ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
    : {};
  const client = new TransitionRouteGroupsClient(clientOptions);

  try {
    const transitionRouteGroup = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/transitionRouteGroups/${transitionRouteGroupId}`,
      displayName: 'updated-route-group',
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
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Transition route group not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}, transitionRouteGroupId=${transitionRouteGroupId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}, transitionRouteGroupId=${transitionRouteGroupId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}, transitionRouteGroupId=${transitionRouteGroupId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error [${err.code}] (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}, transitionRouteGroupId=${transitionRouteGroupId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateTransitionRouteGroup };
// [END dialogflow_v3_transitionroutegroups_transitionroutegroup_update]