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

# [START networkservices_v1_depservice_authzextension_create]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1
from google.protobuf import duration_pb2


def create_authz_extension(
    project_id: str, location_id: str, authz_extension_id: str
) -> None:
    """Creates an AuthzExtension resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location (region such as 'us-central1' or 'global') where the AuthzExtension is located.
        authz_extension_id: The identifier of the AuthzExtension to create.
    """
    client = network_services_v1.DepServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    authz_extension = network_services_v1.AuthzExtension(
        authority="example.com",
        load_balancing_scheme=network_services_v1.LoadBalancingScheme.INTERNAL_MANAGED,
        service=f"https://www.googleapis.com/compute/v1/projects/{project_id}/regions/{location_id}/backendServices/example-backend-service",
        timeout=duration_pb2.Duration(seconds=1),
    )

    request = network_services_v1.CreateAuthzExtensionRequest(
        parent=parent,
        authz_extension_id=authz_extension_id,
        authz_extension=authz_extension,
    )

    try:
        operation = client.create_authz_extension(request=request)
        response = operation.result()
        print(f"Created AuthzExtension: {response.name}")
        print(f"Authority: {response.authority}")
        print(f"Create Time: {response.create_time}")
        print(f"Service: {response.service}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create AuthzExtension {authz_extension_id} in {parent}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_depservice_authzextension_create]