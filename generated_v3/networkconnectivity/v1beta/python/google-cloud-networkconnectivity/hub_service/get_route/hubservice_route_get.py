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

# [START networkconnectivity_v1beta_hubservice_route_get]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta

client = networkconnectivity_v1beta.HubServiceClient()


def get_route(project_id: str, hub_id: str, route_table_id: str, route_id: str) -> None:
    """Retrieves details of a Network Connectivity Center route.

    Args:
        project_id: The Google Cloud project ID.
        hub_id: The ID of the Network Connectivity Center hub.
        route_table_id: The ID of the route table containing the route.
        route_id: The ID of the route to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/global/hubs/{hub_id}/"
        f"routeTables/{route_table_id}/routes/{route_id}"
    )

    request = networkconnectivity_v1beta.GetRouteRequest(
        name=name,
    )

    try:
        response = client.get_route(request=request)
        print(f"Route ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"IP CIDR Range: {response.ip_cidr_range}")
        print(f"Priority: {response.priority}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get route '{route_id}' in route table '{route_table_id}' "
            f"of hub '{hub_id}' (project '{project_id}'): {error}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1beta_hubservice_route_get]