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

# [START discoveryengine_v1beta_aclconfigservice_aclconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.AclConfigServiceClient()


def get_acl_config(project_id: str, location_id: str) -> None:
    """Use the get_acl_config method.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID (for example, 'global').
    """
    name = f"projects/{project_id}/locations/{location_id}/aclConfig"

    try:
        request = discoveryengine_v1beta.GetAclConfigRequest(name=name)
        response = client.get_acl_config(request=request)
        print(f"Retrieved ACL configuration: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetAclConfig request failed for ACL config {name} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END discoveryengine_v1beta_aclconfigservice_aclconfig_get]