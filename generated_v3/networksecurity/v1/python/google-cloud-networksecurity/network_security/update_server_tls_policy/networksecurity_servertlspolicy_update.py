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

# [START networksecurity_v1_networksecurity_servertlspolicy_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1
from google.protobuf import field_mask_pb2

client = network_security_v1.NetworkSecurityClient()


def update_server_tls_policy(
    project_id: str, location_id: str, server_tls_policy_id: str
) -> None:
    """Updates the description of an existing ServerTlsPolicy.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the ServerTlsPolicy (for example, 'global' or 'us-central1').
        server_tls_policy_id: The ID of the existing ServerTlsPolicy to update.
    """
    server_tls_policy_name = (
        f"projects/{project_id}/locations/{location_id}/serverTlsPolicies/{server_tls_policy_id}"
    )

    server_tls_policy = network_security_v1.ServerTlsPolicy(
        name=server_tls_policy_name,
        description="Updated description for the server TLS policy",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    request = network_security_v1.UpdateServerTlsPolicyRequest(
        server_tls_policy=server_tls_policy,
        update_mask=update_mask,
    )

    try:
        operation = client.update_server_tls_policy(request=request)
        response = operation.result()
        print(f"Updated server TLS policy: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update ServerTlsPolicy {server_tls_policy_id} "
            f"in project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_networksecurity_servertlspolicy_update]