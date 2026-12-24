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

// [START gkehub_v1_gkehub_generate_membership_rbac_role_binding_yaml]
'use strict';

const {GkeHubClient} = require('@google-cloud/gke-hub');
const {status} = require('@grpc/grpc-js');

const client = new GkeHubClient();

/**
 * Generates the RBAC RoleBinding YAML for a GKE Hub Membership.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the Membership, such as 'global' or a supported region.
 * @param {string} membershipId - The identifier of an existing GKE Hub Membership.
 * @param {string} rbacrolebindingId - The client-chosen ID for the RBACRoleBinding (RFC 1123 compliant DNS label, for example, 'example-role-binding').
 */
async function generateMembershipRbacRoleBindingYaml(projectId, locationId, membershipId, rbacrolebindingId) {
  try {
    // Resolve the underlying gRPC stub to ensure casing compatibility for the RPC method.
    await client.initialize();
    const stub = await client.gkeHubStub;
    if (stub && typeof stub.generateMembershipRbacRoleBindingYamL !== 'function') {
      const proto = Object.getPrototypeOf(stub) || {};
      const allKeys = [
        'generateMembershipRbacRoleBindingYaml',
        'GenerateMembershipRBACRoleBindingYAML',
        ...Object.getOwnPropertyNames(stub),
        ...Object.getOwnPropertyNames(proto),
      ];
      const targetKey = allKeys.find(
        key =>
          key.toLowerCase() === 'generatemembershiprbacrolebindingyaml' &&
          typeof stub[key] === 'function'
      );
      if (targetKey) {
        stub.generateMembershipRbacRoleBindingYamL = stub[targetKey];
      }
    }

    const parent = `projects/${projectId}/locations/${locationId}/memberships/${membershipId}`;
    const rbacrolebinding = {
      name: `${parent}/rbacrolebindings/${rbacrolebindingId}`,
      role: {
        predefinedRole: 'ANTHOS_SUPPORT',
      },
      user: 'alice@example.com',
    };

    const request = {
      parent,
      rbacrolebinding,
      rbacrolebindingId,
    };

    const [response] = await client.generateMembershipRBACRoleBindingYAML(request);

    console.log('Generated RBAC RoleBinding YAML:');
    console.log(response.roleBindingsYaml);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Membership resource not found (projectId=${projectId}, locationId=${locationId}, membershipId=${membershipId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, membershipId=${membershipId}, rbacrolebindingId=${rbacrolebindingId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, membershipId=${membershipId}): ${err.message}`);
    } else {
      console.error(`error: Failed to generate RBAC RoleBinding YAML (projectId=${projectId}, locationId=${locationId}, membershipId=${membershipId}, rbacrolebindingId=${rbacrolebindingId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { generateMembershipRbacRoleBindingYaml };
// [END gkehub_v1_gkehub_generate_membership_rbac_role_binding_yaml]