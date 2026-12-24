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

# [START networksecurity_v1alpha1_networksecurity_clienttlspolicies_list]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.NetworkSecurityClient()


def list_client_tls_policies(project_id: str, location_id: str) -> None:
    """Lists client TLS policies in a location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the resources are located (for example, 'global' or 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = network_security_v1alpha1.ListClientTlsPoliciesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_client_tls_policies(request=request)
        for policy in page_result:
            print(f"Client TLS Policy: {policy.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the location and project exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListClientTlsPolicies request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1alpha1_networksecurity_clienttlspolicies_list]