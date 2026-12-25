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

# [START networksecurity_v1_securityprofilegroupservice_securityprofilegroup_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1
from google.protobuf import field_mask_pb2

client = network_security_v1.SecurityProfileGroupServiceClient()


def update_security_profile_group(
    project_id: str, location_id: str, security_profile_group_id: str
) -> None:
    """Updates an existing security profile group.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location or region of the security profile group (for
          example, 'global' or 'us-central1').
        security_profile_group_id: The ID of the existing security profile group
          to update.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    security_profile_group = network_security_v1.SecurityProfileGroup(
        name=(
            f"projects/{project_id}/locations/{location_id}"
            f"/securityProfileGroups/{security_profile_group_id}"
        ),
        description="Updated description for the security profile group.",
    )

    request = network_security_v1.UpdateSecurityProfileGroupRequest(
        security_profile_group=security_profile_group,
        update_mask=update_mask,
    )

    try:
        operation = client.update_security_profile_group(request=request)
        response = operation.result()
        print(f"Updated security profile group: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to update security profile group {security_profile_group_id} "
            f"in project {project_id}, location {location_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_securityprofilegroupservice_securityprofilegroup_update]