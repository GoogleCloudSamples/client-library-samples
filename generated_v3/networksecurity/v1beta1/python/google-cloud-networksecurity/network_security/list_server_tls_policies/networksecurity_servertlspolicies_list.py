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

# [START networksecurity_v1beta1_networksecurity_servertlspolicies_list]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1beta1

client = network_security_v1beta1.NetworkSecurityClient()


def list_server_tls_policies(project_id: str, location_id: str) -> None:
    """Use the list_server_tls_policies method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region where the resources are located.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = network_security_v1beta1.ListServerTlsPoliciesRequest(
        parent=parent,
    )

    try:
        response = client.list_server_tls_policies(request=request)
        for policy in response:
            print(f"Server TLS Policy: {policy.name}")
    except google.api_core.exceptions.NotFound as e:
        print(f"Error: Verify that the project and location exist: {e}", file=sys.stderr)
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListServerTlsPolicies request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1beta1_networksecurity_servertlspolicies_list]