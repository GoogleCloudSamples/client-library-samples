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

# [START networkconnectivity_v1beta_hubservice_gatewayadvertisedroute_delete]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta


def delete_gateway_advertised_route(
    project_id: str,
    location_id: str,
    spoke_id: str,
    gateway_advertised_route_id: str,
) -> None:
    """Deletes a gateway advertised route.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the spoke and route reside.
        spoke_id: The ID of the spoke associated with the route.
        gateway_advertised_route_id: The ID of the gateway advertised route to delete.
    """
    client = networkconnectivity_v1beta.HubServiceClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/spokes/{spoke_id}/"
        f"gatewayAdvertisedRoutes/{gateway_advertised_route_id}"
    )

    try:
        operation = client.delete_gateway_advertised_route(name=name)
        operation.result()
        print(f"Deleted gateway advertised route: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete gateway advertised route {gateway_advertised_route_id} "
            f"in spoke {spoke_id}, location {location_id}, project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1beta_hubservice_gatewayadvertisedroute_delete]