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

# [START networkservices_v1_networkservices_tlsroute_update]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1
from google.protobuf import field_mask_pb2

client = network_services_v1.NetworkServicesClient()


def update_tls_route(project_id: str, location_id: str, tls_route_id: str) -> None:
    """Updates an existing TLS route.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location for the TLS route (for example, 'global').
        tls_route_id: The ID of the existing TlsRoute to update.
    """
    route_name = (
        f"projects/{project_id}/locations/{location_id}/tlsRoutes/{tls_route_id}"
    )

    try:
        tls_route = client.get_tls_route(name=route_name)
        tls_route.description = "Updated description for the TLS route"
        update_mask = field_mask_pb2.FieldMask(paths=["description"])

        operation = client.update_tls_route(
            tls_route=tls_route,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated TLS route: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateTlsRoute request failed for TLS route {tls_route_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networkservices_v1_networkservices_tlsroute_update]