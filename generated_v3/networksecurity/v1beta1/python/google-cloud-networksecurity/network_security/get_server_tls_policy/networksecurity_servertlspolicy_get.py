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

# [START networksecurity_v1beta1_networksecurity_servertlspolicy_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1beta1

client = network_security_v1beta1.NetworkSecurityClient()


def get_server_tls_policy(
    project_id: str, location_id: str, server_tls_policy_id: str
) -> None:
    """Retrieve an existing ServerTlsPolicy resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (for example, 'global' or 'us-central1').
        server_tls_policy_id: The caller-chosen identifier of the ServerTlsPolicy. Must be 1-63 characters long, containing only letters, numbers, hyphens, and underscores, and not start with a number (for example, 'server-tls-policy').
    """
    name = f"projects/{project_id}/locations/{location_id}/serverTlsPolicies/{server_tls_policy_id}"

    request = network_security_v1beta1.GetServerTlsPolicyRequest(
        name=name,
    )

    try:
        response = client.get_server_tls_policy(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Allow Open: {response.allow_open}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: ServerTlsPolicy not found (project_id={project_id}, location_id={location_id}, server_tls_policy_id={server_tls_policy_id}): {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to retrieve ServerTlsPolicy (project_id={project_id}, location_id={location_id}, server_tls_policy_id={server_tls_policy_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1beta1_networksecurity_servertlspolicy_get]