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

# [START networksecurity_v1_securityprofilegroupservice_securityprofilegroups_list]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.SecurityProfileGroupServiceClient()


def list_security_profile_groups(project_id: str, location_id: str) -> None:
    """Lists security profile groups in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the service is located (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = network_security_v1.ListSecurityProfileGroupsRequest(
        parent=parent,
    )

    try:
        response = client.list_security_profile_groups(request=request)
        for security_profile_group in response:
            print(f"Security Profile Group: {security_profile_group.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListSecurityProfileGroups failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1_securityprofilegroupservice_securityprofilegroups_list]