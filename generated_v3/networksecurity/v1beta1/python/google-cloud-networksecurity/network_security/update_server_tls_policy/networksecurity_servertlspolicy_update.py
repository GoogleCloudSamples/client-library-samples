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

# [START networksecurity_v1beta1_networksecurity_servertlspolicy_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1beta1
from google.protobuf import field_mask_pb2

client = network_security_v1beta1.NetworkSecurityClient()


def update_server_tls_policy(
    project_id: str, location_id: str, server_tls_policy_id: str
) -> None:
    """Updates an existing ServerTlsPolicy resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location (region or 'global') where the ServerTlsPolicy is located.
        server_tls_policy_id: The identifier of the ServerTlsPolicy to update.
    """
    server_tls_policy = network_security_v1beta1.ServerTlsPolicy(
        name=f"projects/{project_id}/locations/{location_id}/serverTlsPolicies/{server_tls_policy_id}",
        description="Updated server TLS policy description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_server_tls_policy(
            server_tls_policy=server_tls_policy,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated server TLS policy: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update server TLS policy {server_tls_policy_id} "
            f"in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1beta1_networksecurity_servertlspolicy_update]