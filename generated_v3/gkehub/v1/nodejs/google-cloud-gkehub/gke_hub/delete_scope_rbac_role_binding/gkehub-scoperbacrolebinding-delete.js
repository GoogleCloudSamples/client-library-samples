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

// [START gkehub_v1_gkehub_scoperbacrolebinding_delete]

const {GkeHubClient} = require('@google-cloud/gke-hub');
const {status} = require('@grpc/grpc-js');

const client = new GkeHubClient();

/**
 * Use the deleteScopeRBACRoleBinding method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or 'global') where the Scope RBAC role binding is located.
 * @param {string} scopeId - The client-assigned ID of the Scope containing the RBACRoleBinding.
 * @param {string} rbacrolebindingId - The client-assigned ID of the Scope RBACRoleBinding to delete.
 */
async function deleteScopeRbacRoleBinding(projectId, locationId, scopeId, rbacrolebindingId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/scopes/${scopeId}/rbacrolebindings/${rbacrolebindingId}`;

    const [operation] = await client.deleteScopeRBACRoleBinding({name});

    if (operation && typeof operation.promise === 'function') {
      await operation.promise();
    } else if (operation && client.operationsClient) {
      let currentOperation = operation;
      while (!currentOperation.done) {
        await new Promise(resolve => setTimeout(resolve, 1000));
        const [updatedOperation] = await client.operationsClient.getOperation({
          name: operation.name,
        });
        currentOperation = updatedOperation;
      }
      if (currentOperation.error) {
        throw new Error(currentOperation.error.message);
      }
    }

    console.log(`Deleted Scope RBAC role binding: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: deleteScopeRBACRoleBinding failed for RBAC role binding ${rbacrolebindingId} in scope ${scopeId}, project ${projectId}, location ${locationId}: ${err.message}`
    );
  }
}

// [END gkehub_v1_gkehub_scoperbacrolebinding_delete]

module.exports = { deleteScopeRbacRoleBinding };