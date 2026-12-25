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

# [START networksecurity_v1_securityprofilegroupservice_securityprofilegroup_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.SecurityProfileGroupServiceClient()


def get_security_profile_group(
    project_id: str, location_id: str, security_profile_group_id: str
) -> None:
    """Retrieves details of a security profile group.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the security profile group resides.
        security_profile_group_id: The ID of the security profile group to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/securityProfileGroups/{security_profile_group_id}"

    request = network_security_v1.GetSecurityProfileGroupRequest(name=name)

    try:
        response = client.get_security_profile_group(request=request)
        print(f"Retrieved security profile group: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetSecurityProfileGroup request failed for security profile group "
            f"{security_profile_group_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1_securityprofilegroupservice_securityprofilegroup_get]