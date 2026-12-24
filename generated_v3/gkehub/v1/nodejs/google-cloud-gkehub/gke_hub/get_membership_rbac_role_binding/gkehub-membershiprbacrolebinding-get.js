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

// [START gkehub_v1_gkehub_membershiprbacrolebinding_get]

const {GkeHubClient} = require('@google-cloud/gke-hub');
const {status} = require('@grpc/grpc-js');

const client = new GkeHubClient();

/**
 * Use the getMembershipRBACRoleBinding method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or 'global' where the Membership and RBACRoleBinding are located.
 * @param {string} membershipId - The client-chosen ID of the Fleet Membership.
 * @param {string} rbacrolebindingId - The client-chosen ID of the RBACRoleBinding.
 */
async function getMembershipRbacRoleBinding(projectId, locationId, membershipId, rbacrolebindingId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/memberships/${membershipId}/rbacrolebindings/${rbacrolebindingId}`;

    const [response] = await client.getMembershipRBACRoleBinding({name});

    console.log(`Retrieved RBAC role binding: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetMembershipRBACRoleBinding request failed for role binding ${rbacrolebindingId} in membership ${membershipId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END gkehub_v1_gkehub_membershiprbacrolebinding_get]

module.exports = { getMembershipRbacRoleBinding };