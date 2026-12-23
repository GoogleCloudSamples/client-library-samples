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

# [START networkservices_v1_networkservices_gateway_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def delete_gateway(project_id: str, location_id: str, gateway_id: str) -> None:
    """Delete a Gateway resource in Google Cloud Network Services.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region where the Gateway is located (for example, 'us-central1' or 'global').
        gateway_id: The caller-specified ID of the Gateway to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/gateways/{gateway_id}"

    try:
        operation = client.delete_gateway(name=name)
        operation.result()
        print(f"Deleted gateway: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteGateway request failed for gateway {gateway_id} in"
            f" location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )


# [END networkservices_v1_networkservices_gateway_delete]