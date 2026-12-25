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

# [START networkservices_v1_depservice_authzextension_update]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1
from google.protobuf import field_mask_pb2

client = network_services_v1.DepServiceClient()


def update_authz_extension(
    project_id: str, location_id: str, authz_extension_id: str
) -> None:
    """Updates an existing authorization extension resource.

    Args:
        project_id: The ID of the Google Cloud project that contains the authorization extension.
        location_id: The location of the authorization extension, such as 'global' or a supported Google Cloud region.
        authz_extension_id: The identifier of the existing AuthzExtension resource to update.
    """
    authz_extension_name = (
        f"projects/{project_id}/locations/{location_id}/authzExtensions/{authz_extension_id}"
    )

    authz_extension = network_services_v1.AuthzExtension(
        name=authz_extension_name,
        description="Updated authorization extension",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_authz_extension(
            authz_extension=authz_extension,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated authorization extension: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateAuthzExtension failed for authz extension {authz_extension_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END networkservices_v1_depservice_authzextension_update]