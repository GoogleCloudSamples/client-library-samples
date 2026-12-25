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

# [START networksecurity_v1alpha1_networksecurity_tlsinspectionpolicy_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.NetworkSecurityClient()


def delete_tls_inspection_policy(
    project_id: str, location_id: str, tls_inspection_policy_id: str
) -> None:
    """Deletes a TLS inspection policy.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region or global) for the TlsInspectionPolicy.
        tls_inspection_policy_id: The ID of the TlsInspectionPolicy to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/tlsInspectionPolicies/{tls_inspection_policy_id}"

    try:
        operation = client.delete_tls_inspection_policy(name=name)
        operation.result()
        print(f"Deleted TLS inspection policy: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete TLS inspection policy {tls_inspection_policy_id} "
            f"in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_networksecurity_tlsinspectionpolicy_delete]