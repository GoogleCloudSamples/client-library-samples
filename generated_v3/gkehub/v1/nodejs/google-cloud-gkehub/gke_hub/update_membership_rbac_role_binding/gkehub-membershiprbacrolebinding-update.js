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

// [START gkehub_v1_gkehub_membershiprbacrolebinding_update]

const {GkeHubClient} = require('@google-cloud/gke-hub');
const {status} = require('@grpc/grpc-js');

const client = new GkeHubClient();

/**
 * Updates an existing Membership RBACRoleBinding.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the Membership RBACRoleBinding.
 * @param {string} membershipId - The membership identifier.
 * @param {string} rbacrolebindingId - The Membership RBACRoleBinding identifier.
 */
async function updateMembershipRbacRoleBinding(projectId, locationId, membershipId, rbacrolebindingId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/memberships/${membershipId}/rbacrolebindings/${rbacrolebindingId}`;

    // Retrieve the existing resource to preserve required role and principal configurations
    const [existingRoleBinding] = await client.getMembershipRBACRoleBinding({
      name,
    });

    const rbacrolebinding = {
      ...existingRoleBinding,
      name,
      labels: {
        ...(existingRoleBinding.labels || {}),
        env: 'test',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    let [response] = await client.updateMembershipRBACRoleBinding({
      rbacrolebinding,
      updateMask,
    });
    if (typeof response?.promise === 'function') {
      [response] = await response.promise();
    }

    console.log(`Updated Membership RBACRoleBinding: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: updateMembershipRBACRoleBinding failed for RBACRoleBinding ${rbacrolebindingId} in membership ${membershipId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END gkehub_v1_gkehub_membershiprbacrolebinding_update]

module.exports = { updateMembershipRbacRoleBinding };