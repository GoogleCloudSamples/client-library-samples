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

# [START networksecurity_v1_securityprofilegroupservice_securityprofilegroup_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.SecurityProfileGroupServiceClient()


def delete_security_profile_group(
    project_id: str, location_id: str, security_profile_group_id: str
) -> None:
    """Deletes a SecurityProfileGroup resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the SecurityProfileGroup, for
          example, 'global'.
        security_profile_group_id: The ID of the SecurityProfileGroup to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/securityProfileGroups/{security_profile_group_id}"

    try:
        operation = client.delete_security_profile_group(name=name)
        operation.result()
        print(f"Deleted Security Profile Group: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete SecurityProfileGroup "
            f"(project_id={project_id}, location_id={location_id}, "
            f"security_profile_group_id={security_profile_group_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_securityprofilegroupservice_securityprofilegroup_delete]