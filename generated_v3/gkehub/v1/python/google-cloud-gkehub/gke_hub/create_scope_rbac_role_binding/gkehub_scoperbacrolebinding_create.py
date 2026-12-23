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

# [START gkehub_v1_gkehub_scoperbacrolebinding_create]
import sys

import google.api_core.exceptions
from google.cloud import gkehub_v1


def create_scope_rbac_role_binding(
    project_id: str,
    location_id: str,
    scope_id: str,
    rbacrolebinding_id: str,
) -> None:
    """Creates a Scope RBAC Role Binding in Google Kubernetes Engine Fleet.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        scope_id: The ID of the parent Scope.
        rbacrolebinding_id: The client-chosen ID for the RBAC role binding.
    """
    client = gkehub_v1.GkeHubClient()

    parent = f"projects/{project_id}/locations/{location_id}/scopes/{scope_id}"
    rbacrolebinding = gkehub_v1.RBACRoleBinding(
        user="example-user@example.com",
        role=gkehub_v1.RBACRoleBinding.Role(
            predefined_role=gkehub_v1.RBACRoleBinding.Role.PredefinedRoles.ADMIN
        ),
    )

    try:
        operation = client.create_scope_rbac_role_binding(
            parent=parent,
            rbacrolebinding=rbacrolebinding,
            rbacrolebinding_id=rbacrolebinding_id,
        )
        response = operation.result()
        print(f"Created Scope RBAC Role Binding: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the resource does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateScopeRBACRoleBinding request failed for RBAC role binding {rbacrolebinding_id} in scope {scope_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END gkehub_v1_gkehub_scoperbacrolebinding_create]