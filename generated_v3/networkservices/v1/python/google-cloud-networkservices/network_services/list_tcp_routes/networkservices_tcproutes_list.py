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

# [START networkservices_v1_networkservices_tcproutes_list]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def list_tcp_routes(project_id: str, location_id: str) -> None:
    """Lists TCP routes in a specified project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = network_services_v1.ListTcpRoutesRequest(parent=parent)

    try:
        page_result = client.list_tcp_routes(request=request)
        for tcp_route in page_result:
            print(f"Creation Date: {tcp_route.create_time}")
            print(f"Resource ID: {tcp_route.name}")
            print(f"Rules Count: {len(tcp_route.rules)}")
    except google.api_core.exceptions.GoogleAPIError as error:
        print(
            f"error: failed to list TCP routes for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_networkservices_tcproutes_list]