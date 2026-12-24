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

# [START networksecurity_v1alpha1_networksecurity_servertlspolicy_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1


def get_server_tls_policy(
    project_id: str, location_id: str, server_tls_policy_id: str
) -> None:
    """Use the get_server_tls_policy method to retrieve a Server TLS policy.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location (region or 'global') where the ServerTlsPolicy is located (for example, 'global' or 'us-central1').
        server_tls_policy_id: The identifier of the ServerTlsPolicy (for example, 'server-mtls-policy').
    """
    client = network_security_v1alpha1.NetworkSecurityClient()
    name = (
        f"projects/{project_id}/locations/{location_id}/serverTlsPolicies/{server_tls_policy_id}"
    )

    request = network_security_v1alpha1.GetServerTlsPolicyRequest(name=name)

    try:
        response = client.get_server_tls_policy(request=request)
        print(f"Retrieved Server TLS policy: {response.name}")
        print(f"Create time: {response.create_time}")
    except google.api_core.exceptions.NotFound:
        print(
            f"error: Server TLS policy not found: project_id={project_id}, location_id={location_id}, server_tls_policy_id={server_tls_policy_id}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to retrieve Server TLS policy (project_id={project_id}, location_id={location_id}, server_tls_policy_id={server_tls_policy_id}): {error.message}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_networksecurity_servertlspolicy_get]