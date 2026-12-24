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

# [START networkservices_v1_networkservices_gateway_get]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def get_gateway(project_id: str, location_id: str, gateway_id: str) -> None:
    """Retrieves an existing Gateway resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the gateway is located.
        gateway_id: The identifier of the gateway to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/gateways/{gateway_id}"
    request = network_services_v1.GetGatewayRequest(name=name)

    try:
        response = client.get_gateway(request=request)
        print(f"Retrieved Gateway: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetGateway request failed for gateway {gateway_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END networkservices_v1_networkservices_gateway_get]