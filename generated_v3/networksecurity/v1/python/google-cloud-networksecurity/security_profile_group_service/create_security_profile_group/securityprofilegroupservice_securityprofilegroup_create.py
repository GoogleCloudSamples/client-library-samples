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

# [START networksecurity_v1_securityprofilegroupservice_securityprofilegroup_create]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1


def create_security_profile_group(
    project_id: str,
    location_id: str,
    security_profile_group_id: str,
    security_profile_id: str,
) -> None:
    """Creates a SecurityProfileGroup resource.

    Args:
        project_id: The ID of the Google Cloud project where the SecurityProfileGroup is created.
        location_id: The Google Cloud location where the resource is located (for example, 'global' or 'us-central1').
        security_profile_group_id: The user-specified ID of the SecurityProfileGroup to create. Must be 1-63 characters, containing only letters, numbers, hyphens, and underscores, and cannot start with a number (for example, 'example-security-profile-group').
        security_profile_id: The ID of an existing Threat Prevention SecurityProfile resource to attach to the group (for example, 'example-security-profile').
    """
    client = network_security_v1.SecurityProfileGroupServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    security_profile_group = network_security_v1.SecurityProfileGroup(
        description="Example Security Profile Group",
        threat_prevention_profile=f"{parent}/securityProfiles/{security_profile_id}",
    )

    request = network_security_v1.CreateSecurityProfileGroupRequest(
        parent=parent,
        security_profile_group_id=security_profile_group_id,
        security_profile_group=security_profile_group,
    )

    try:
        operation = client.create_security_profile_group(request=request)
        response = operation.result()
        print(f"Created SecurityProfileGroup: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"ETag: {response.etag}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create SecurityProfileGroup {security_profile_group_id} in {parent}: {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_securityprofilegroupservice_securityprofilegroup_create]