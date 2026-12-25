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

# [START networksecurity_v1alpha1_organizationsecurityprofilegroupservice_securityprofilegroup_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.OrganizationSecurityProfileGroupServiceClient()


def get_security_profile_group(
    projects_organization_id: str,
    location_id: str,
    security_profile_group_id: str,
) -> None:
    """Use the get_security_profile_group method

    Args:
        projects_organization_id: ID of the ProjectsOrganization (for example, 'example-projectsorganization-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        security_profile_group_id: ID of the SecurityProfileGroup (for example, 'example-securityprofilegroup-id')
    """
    if not projects_organization_id.startswith(("organizations/", "projects/")):
        projects_organization_id = f"organizations/{projects_organization_id}"
    name = f"{projects_organization_id}/locations/{location_id}/securityProfileGroups/{security_profile_group_id}"

    try:
        response = client.get_security_profile_group(name=name)
        print(f"Retrieved security profile group: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetSecurityProfileGroup request failed for security profile group"
            f" {security_profile_group_id} in location {location_id} and parent"
            f" {projects_organization_id}: {e}",
            file=sys.stderr,
        )


# [END networksecurity_v1alpha1_organizationsecurityprofilegroupservice_securityprofilegroup_get]