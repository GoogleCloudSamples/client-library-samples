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

# [START gkehub_v1_gkehub_scopenamespace_update]
import sys

import google.api_core.exceptions
from google.cloud import gkehub_v1
from google.protobuf import field_mask_pb2

client = gkehub_v1.GkeHubClient()


def update_scope_namespace(
    project_id: str, location_id: str, scope_id: str, namespace_id: str
) -> None:
    """Use the update_scope_namespace method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location.
        scope_id: The client-assigned ID of the Fleet Scope.
        namespace_id: The client-assigned ID of the fleet namespace to update. Must be a valid RFC 1123 DNS label up to 63 characters.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])
    namespace_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"scopes/{scope_id}/namespaces/{namespace_id}"
    )
    scope_namespace = gkehub_v1.Namespace(
        name=namespace_name,
        labels={"env": "test"},
    )

    try:
        operation = client.update_scope_namespace(
            scope_namespace=scope_namespace,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated scope namespace: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the scope namespace exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateScopeNamespace failed for namespace {namespace_id} under scope {scope_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END gkehub_v1_gkehub_scopenamespace_update]