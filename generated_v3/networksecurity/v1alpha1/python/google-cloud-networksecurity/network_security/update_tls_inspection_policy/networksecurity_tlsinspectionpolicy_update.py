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

# [START networksecurity_v1alpha1_networksecurity_tlsinspectionpolicy_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1
from google.protobuf import field_mask_pb2

client = network_security_v1alpha1.NetworkSecurityClient()


def update_tls_inspection_policy(
    project_id: str, location_id: str, tls_inspection_policy_id: str
) -> None:
    """Updates the description of an existing TLS inspection policy.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location where the TLS inspection policy is defined.
        tls_inspection_policy_id: The ID of the TLS inspection policy to update.
    """
    policy_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"tlsInspectionPolicies/{tls_inspection_policy_id}"
    )

    tls_inspection_policy = network_security_v1alpha1.TlsInspectionPolicy(
        name=policy_name,
        description="Updated TLS inspection policy description.",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_tls_inspection_policy(
            tls_inspection_policy=tls_inspection_policy,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated TLS inspection policy: {response.name}")
        print(f"CA Pool: {response.ca_pool}")
        print(f"Create Time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Update Time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update TLS inspection policy '{tls_inspection_policy_id}' "
            f"in project '{project_id}' and location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_networksecurity_tlsinspectionpolicy_update]