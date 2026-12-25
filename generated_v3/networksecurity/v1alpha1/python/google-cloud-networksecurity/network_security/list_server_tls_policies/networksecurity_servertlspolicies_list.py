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

# [START networksecurity_v1alpha1_networksecurity_servertlspolicies_list]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.NetworkSecurityClient()


def list_server_tls_policies(project_id: str, location_id: str) -> None:
    """Lists Server TLS policies in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global' or 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = network_security_v1alpha1.ListServerTlsPoliciesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_server_tls_policies(request=request)
        for policy in page_result:
            print(f"Policy Name: {policy.name}")
            print(f"Description: {policy.description}")
            print(f"Create Time: {policy.create_time}")
            print(f"Update Time: {policy.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list server TLS policies for project={project_id}, location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_networksecurity_servertlspolicies_list]