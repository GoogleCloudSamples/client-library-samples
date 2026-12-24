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

# [START networkservices_v1_networkservices_tlsroute_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def delete_tls_route(project_id: str, location_id: str, tls_route_id: str) -> None:
    """Use the delete_tls_route method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region or global) where the TLS route is located.
        tls_route_id: The caller-chosen identifier of the TlsRoute to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/tlsRoutes/{tls_route_id}"

    try:
        operation = client.delete_tls_route(name=name)
        operation.result()
        print(f"Deleted TLS route: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteTlsRoute request failed for TLS route {tls_route_id} "
            f"in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networkservices_v1_networkservices_tlsroute_delete]