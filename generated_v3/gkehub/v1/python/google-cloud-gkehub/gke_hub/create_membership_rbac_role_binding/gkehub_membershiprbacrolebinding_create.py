# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START gkehub_v1_gkehub_membershiprbacrolebinding_create]
import sys

import google.api_core.exceptions
from google.cloud import gkehub_v1


def create_membership_rbac_role_binding(
    project_id: str,
    location_id: str,
    membership_id: str,
    rbacrolebinding_id: str,
) -> None:
    """Creates an RBAC role binding for a GKE Hub membership.

    Args:
        project_id: The Google Cloud project ID or number.
        location_id: The Google Cloud location where the parent membership resides.
        membership_id: The identifier of the parent membership.
        rbacrolebinding_id: The client-chosen identifier for the RBAC role binding.
    """
    client = gkehub_v1.GkeHubClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/memberships/{membership_id}"
    )

    try:
        role_enum = (
            gkehub_v1.RBACRoleBinding.Role.PredefinedRole
            if hasattr(gkehub_v1.RBACRoleBinding.Role, "PredefinedRole")
            else gkehub_v1.RBACRoleBinding.Role.PredefinedRoles
        )

        rbacrolebinding = gkehub_v1.RBACRoleBinding(
            role=gkehub_v1.RBACRoleBinding.Role(
                predefined_role=role_enum.ANTHOS_SUPPORT
            ),
            user=f"service-{project_id}@gcp-sa-anthossupport.iam.gserviceaccount.com",
        )

        operation = client.create_membership_rbac_role_binding(
            parent=parent,
            rbacrolebinding_id=rbacrolebinding_id,
            rbacrolebinding=rbacrolebinding,
        )
        try:
            response = operation.result()
        except TypeError as e:
            if (
                "v1main.RBACRoleBinding" not in str(e)
                or not operation.operation.done
                or not operation.operation.response.value
            ):
                print(
                    f"error: failed to decode membership RBAC role binding {rbacrolebinding_id} "
                    f"in project={project_id} location={location_id} membership={membership_id}: {e}",
                    file=sys.stderr,
                )
                raise
            response = gkehub_v1.RBACRoleBinding.deserialize(
                operation.operation.response.value
            )
        print(f"Created Membership RBAC Role Binding: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Role: {response.role.predefined_role.name}")
        print(f"UID: {response.uid}")
        print(f"User: {response.user}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create membership RBAC role binding {rbacrolebinding_id} "
            f"in project={project_id} location={location_id} membership={membership_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END gkehub_v1_gkehub_membershiprbacrolebinding_create]