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

# [START networkservices_v1_depservice_lbrouteextension_get]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.DepServiceClient()


def get_lb_route_extension(
    project_id: str, location_id: str, lb_route_extension_id: str
) -> None:
    """Retrieves a specified LbRouteExtension resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region (for example, `global` or `us-central1`).
        lb_route_extension_id: The identifier of the LbRouteExtension resource to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/lbRouteExtensions/{lb_route_extension_id}"

    request = network_services_v1.GetLbRouteExtensionRequest(
        name=name,
    )

    try:
        response = client.get_lb_route_extension(request=request)
        print(f"Retrieved LbRouteExtension: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Extension Chains: {len(response.extension_chains)}")
        print(f"Forwarding Rules: {list(response.forwarding_rules)}")
        print(f"Load Balancing Scheme: {response.load_balancing_scheme.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get LbRouteExtension {lb_route_extension_id} "
            f"in project={project_id}, location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_depservice_lbrouteextension_get]