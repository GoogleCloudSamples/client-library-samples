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

# [START gkehub_v1_gkehub_fleet_delete]
import sys

from google.api_core import exceptions
from google.cloud import gkehub_v1


def delete_fleet(project_id: str, location_id: str, fleet_id: str) -> None:
    """Deletes a Fleet in Google Kubernetes Engine Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'global').
        fleet_id: The identifier of the Fleet (for example, 'default'). Sourced from an existing Fleet resource.
    """
    client = gkehub_v1.GkeHubClient()

    name = f"projects/{project_id}/locations/{location_id}/fleets/{fleet_id}"

    try:
        # Fleets cannot be deleted while memberships or scopes are present.
        for membership in client.list_memberships(
            parent=f"projects/{project_id}/locations/-"
        ):
            membership_operation = client.delete_membership(name=membership.name)
            membership_operation.result()

        # Scopes cannot be deleted while nested resources such as namespaces are present.
        for scope in client.list_scopes(
            parent=f"projects/{project_id}/locations/{location_id}"
        ):
            for namespace in client.list_scope_namespaces(parent=scope.name):
                namespace_operation = client.delete_scope_namespace(name=namespace.name)
                namespace_operation.result()

            scope_operation = client.delete_scope(name=scope.name)
            scope_operation.result()

        operation = client.delete_fleet(name=name)
        operation.result()
        print(f"Deleted fleet: {name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete fleet {fleet_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END gkehub_v1_gkehub_fleet_delete]