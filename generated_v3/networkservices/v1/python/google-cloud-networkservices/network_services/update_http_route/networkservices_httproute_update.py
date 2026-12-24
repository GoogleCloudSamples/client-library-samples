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

# [START networkservices_v1_networkservices_httproute_update]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1
from google.protobuf import field_mask_pb2


def update_http_route(project_id: str, location_id: str, http_route_id: str) -> None:
    """Updates an existing HTTP route.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or "global" location of the HttpRoute.
        http_route_id: The identifier of the existing HttpRoute to update.
    """
    client = network_services_v1.NetworkServicesClient()

    route_name = (
        f"projects/{project_id}/locations/{location_id}/httpRoutes/{http_route_id}"
    )

    try:
        existing_route = client.get_http_route(name=route_name)
        http_route = network_services_v1.HttpRoute(
            name=route_name,
            hostnames=existing_route.hostnames,
            description="Updated description for the HTTP route",
        )
        update_mask = field_mask_pb2.FieldMask(paths=["description"])

        operation = client.update_http_route(
            http_route=http_route,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated HTTP route: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Hostnames: {list(response.hostnames)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update HTTP route {http_route_id} in project {project_id} location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_networkservices_httproute_update]