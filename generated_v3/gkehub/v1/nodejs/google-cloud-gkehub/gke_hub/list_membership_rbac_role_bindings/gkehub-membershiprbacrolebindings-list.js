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

// [START gkehub_v1_gkehub_membershiprbacrolebindings_list]

const {GkeHubClient} = require('@google-cloud/gke-hub');
const {status} = require('@grpc/grpc-js');

const client = new GkeHubClient();

/**
 * Lists GKE Hub Membership RBAC Role Bindings.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location of the target Membership.
 * @param {string} membershipId - The client-assigned ID of the GKE Hub Membership.
 */
async function listMembershipRbacRoleBindings(projectId, locationId, membershipId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/memberships/${membershipId}`;

    const [response] = await client.listMembershipRBACRoleBindings({
      parent,
    });

    const roleBindings = Array.isArray(response)
      ? response
      : response?.rbacRoleBindings || response?.rbac_role_bindings || [];

    if (roleBindings.length === 0) {
      console.log(`No RBAC role bindings found for membership ${membershipId}.`);
    } else {
      for (const roleBinding of roleBindings) {
        console.log(`Role binding: ${roleBinding.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListMembershipRBACRoleBindings failed for membership ${membershipId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END gkehub_v1_gkehub_membershiprbacrolebindings_list]

module.exports = { listMembershipRbacRoleBindings };