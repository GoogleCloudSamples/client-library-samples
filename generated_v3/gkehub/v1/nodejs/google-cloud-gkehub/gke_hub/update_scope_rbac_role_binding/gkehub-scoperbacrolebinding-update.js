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

// [START gkehub_v1_gkehub_scoperbacrolebinding_update]

const {GkeHubClient} = require('@google-cloud/gke-hub');
const {status} = require('@grpc/grpc-js');

const client = new GkeHubClient();

/**
 * Updates a Scope RBACRoleBinding.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} scopeId - The ID of the Fleet Scope.
 * @param {string} rbacrolebindingId - The client-assigned ID of the Scope RBACRoleBinding to update.
 */
async function updateScopeRbacRoleBinding(projectId, locationId, scopeId, rbacrolebindingId) {
  try {
    const rbacrolebinding = {
      name: `projects/${projectId}/locations/${locationId}/scopes/${scopeId}/rbacrolebindings/${rbacrolebindingId}`,
      labels: {
        status: 'updated',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    let [response] = await client.updateScopeRBACRoleBinding({
      rbacrolebinding,
      updateMask,
    });

    if (typeof response?.promise === 'function') {
      [response] = await response.promise();
    }

    console.log(`Updated Scope RBACRoleBinding: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateScopeRBACRoleBinding request failed for RBACRoleBinding ${rbacrolebindingId} in scope ${scopeId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END gkehub_v1_gkehub_scoperbacrolebinding_update]

module.exports = { updateScopeRbacRoleBinding };