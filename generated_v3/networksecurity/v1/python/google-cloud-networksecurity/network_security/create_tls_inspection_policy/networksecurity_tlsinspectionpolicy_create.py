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

# [START networksecurity_v1_networksecurity_tlsinspectionpolicy_create]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.NetworkSecurityClient()


def create_tls_inspection_policy(
    project_id: str,
    location_id: str,
    tls_inspection_policy_id: str,
    ca_pool_id: str,
) -> None:
    """Create a TLS inspection policy in Network Security.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        tls_inspection_policy_id: Caller-chosen identifier of the TlsInspectionPolicy to create (for example, 'example-tls-inspection-policy').
        ca_pool_id: Identifier of the existing Private CA pool (for example, 'example-ca-pool') used to issue interception certificates.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    ca_pool_path = (
        f"projects/{project_id}/locations/{location_id}/caPools/{ca_pool_id}"
    )

    tls_inspection_policy = network_security_v1.TlsInspectionPolicy(
        ca_pool=ca_pool_path,
        description="Example TLS Inspection Policy",
    )

    try:
        operation = client.create_tls_inspection_policy(
            parent=parent,
            tls_inspection_policy_id=tls_inspection_policy_id,
            tls_inspection_policy=tls_inspection_policy,
        )
        response = operation.result()
        print(f"Created TLS inspection policy: {response.name}")
        print(f"CA Pool: {response.ca_pool}")
        print(f"Create Time: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create TLS inspection policy "
            f"(project_id={project_id}, location_id={location_id}, "
            f"tls_inspection_policy_id={tls_inspection_policy_id}, ca_pool_id={ca_pool_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_networksecurity_tlsinspectionpolicy_create]