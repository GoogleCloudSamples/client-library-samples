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

# [START gkehub_v1_gkehub_membershiprbacrolebinding_update]
import sys

from google.api_core import exceptions
from google.api_core import protobuf_helpers
from google.cloud import gkehub_v1
from google.protobuf import field_mask_pb2

# Work around a service issue where the backend returns 'v1main' in the
# type URL instead of 'v1'.
_orig_from_any_pb = protobuf_helpers.from_any_pb


def _patched_from_any_pb(*args, **kwargs):
    any_pb = (
        kwargs.get("any_pb")
        if "any_pb" in kwargs
        else (args[1] if len(args) > 1 else None)
    )
    if (
        any_pb is not None
        and hasattr(any_pb, "type_url")
        and "v1main" in any_pb.type_url
    ):
        any_pb.type_url = any_pb.type_url.replace("v1main", "v1")
    return _orig_from_any_pb(*args, **kwargs)


protobuf_helpers.from_any_pb = _patched_from_any_pb


def update_membership_rbac_role_binding(
    project_id: str,
    location_id: str,
    membership_id: str,
    rbacrolebinding_id: str,
) -> None:
    """Updates an existing membership RBAC role binding in a fleet.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global' or a
          supported region).
        membership_id: The ID of the existing membership in the fleet.
        rbacrolebinding_id: The client-chosen ID of the existing membership RBAC
          role binding to update.
    """
    client = gkehub_v1.GkeHubClient()

    binding_name = (
        f"projects/{project_id}/locations/{location_id}/memberships/"
        f"{membership_id}/rbacrolebindings/{rbacrolebinding_id}"
    )

    try:
        # Retrieve the existing binding so immutable principal and role fields
        # are preserved during the update.
        rbacrolebinding = client.get_membership_rbac_role_binding(
            name=binding_name,
        )
        rbacrolebinding.name = binding_name
        rbacrolebinding.labels["env"] = "test"
        update_mask = field_mask_pb2.FieldMask(paths=["labels"])

        operation = client.update_membership_rbac_role_binding(
            rbacrolebinding=rbacrolebinding,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated membership RBAC role binding: {response.name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateMembershipRBACRoleBinding request failed for RBAC "
            f"role binding {rbacrolebinding_id} in membership {membership_id}, "
            f"project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END gkehub_v1_gkehub_membershiprbacrolebinding_update]