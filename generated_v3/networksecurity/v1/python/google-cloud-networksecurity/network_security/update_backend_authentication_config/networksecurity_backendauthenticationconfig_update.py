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

# [START networksecurity_v1_networksecurity_backendauthenticationconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1
from google.protobuf import field_mask_pb2

client = network_security_v1.NetworkSecurityClient()


def update_backend_authentication_config(
    project_id: str, location_id: str, backend_authentication_config_id: str
) -> None:
    """Use the update_backend_authentication_config method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region for the resource, such as 'global' or a supported region like 'us-central1'.
        backend_authentication_config_id: The identifier of the existing BackendAuthenticationConfig to update. Caller-chosen when created, 1-63 characters containing only letters, numbers, hyphens, and underscores, not starting with a number.
    """
    backend_authentication_config_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backendAuthenticationConfigs/{backend_authentication_config_id}"
    )

    backend_authentication_config = network_security_v1.BackendAuthenticationConfig(
        name=backend_authentication_config_name,
        description="Updated backend authentication configuration",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_backend_authentication_config(
            backend_authentication_config=backend_authentication_config,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated backend authentication config: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateBackendAuthenticationConfig request failed for "
            f"backend authentication config {backend_authentication_config_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1_networksecurity_backendauthenticationconfig_update]