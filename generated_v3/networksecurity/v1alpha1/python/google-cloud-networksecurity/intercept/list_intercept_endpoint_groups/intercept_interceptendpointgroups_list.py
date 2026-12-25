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

# [START networksecurity_v1alpha1_intercept_interceptendpointgroups_list]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.InterceptClient()


def list_intercept_endpoint_groups(project_id: str, location_id: str) -> None:
    """Lists intercept endpoint groups in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID, typically 'global'.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = network_security_v1alpha1.ListInterceptEndpointGroupsRequest(
        parent=parent,
    )

    try:
        response = client.list_intercept_endpoint_groups(request=request)
        for endpoint_group in response:
            print(f"Endpoint group name: {endpoint_group.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the project and location exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListInterceptEndpointGroups request failed for project"
            f" {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1alpha1_intercept_interceptendpointgroups_list]