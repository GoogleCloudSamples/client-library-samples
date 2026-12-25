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

# [START networkservices_v1_networkservices_gateway_create]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1


def create_gateway(project_id: str, location_id: str, gateway_id: str) -> None:
    """Creates a Gateway resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the gateway is created (for example, 'global').
        gateway_id: The ID of the Gateway (for example, 'example-gateway-id').
    """
    client = network_services_v1.NetworkServicesClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    gateway = network_services_v1.Gateway(
        type_=network_services_v1.Gateway.Type.OPEN_MESH,
        ports=[443],
        scope="example-scope",
    )

    try:
        operation = client.create_gateway(
            parent=parent,
            gateway_id=gateway_id,
            gateway=gateway,
        )
        response = operation.result()
        print(f"Created Gateway: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create gateway '{gateway_id}' in project '{project_id}' location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_networkservices_gateway_create]