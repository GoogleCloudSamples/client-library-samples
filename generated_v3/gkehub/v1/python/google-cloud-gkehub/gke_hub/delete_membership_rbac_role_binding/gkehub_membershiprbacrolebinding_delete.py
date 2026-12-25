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

# [START gkehub_v1_gkehub_membershiprbacrolebinding_delete]
import sys

import google.api_core.exceptions
from google.cloud import gkehub_v1

client = gkehub_v1.GkeHubClient()


def delete_membership_rbac_role_binding(
    project_id: str,
    location_id: str,
    membership_id: str,
    rbacrolebinding_id: str,
) -> None:
    """Delete an RBAC role binding from a GKE Hub membership.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or 'global' where the membership is located.
        membership_id: The ID of the Membership.
        rbacrolebinding_id: The client-chosen ID of the RBACRoleBinding.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/memberships/{membership_id}/rbacrolebindings/{rbacrolebinding_id}"
    )

    try:
        operation = client.delete_membership_rbac_role_binding(name=name)
        operation.result()
        print(f"Deleted RBAC role binding: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            (
                "Error: DeleteMembershipRBACRoleBinding request failed for "
                f"RBAC role binding {rbacrolebinding_id} in membership "
                f"{membership_id}, location {location_id}, project {project_id}: {e}"
            ),
            file=sys.stderr,
        )
# [END gkehub_v1_gkehub_membershiprbacrolebinding_delete]