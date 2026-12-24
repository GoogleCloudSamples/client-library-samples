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

# [START cloudkms_v1_keymanagementservice_retiredresource_get]
import sys

import google.api_core.exceptions
from google.cloud import kms_v1

client = kms_v1.KeyManagementServiceClient()


def get_retired_resource(
    project_id: str, location_id: str, retired_resource_id: str
) -> None:
    """Retrieves a retired resource from Cloud Key Management Service.

    Args:
        project_id: The Google Cloud project ID where the retired resource resides.
        location_id: The Cloud KMS location (for example, 'global' or 'us-central1').
        retired_resource_id: The server-generated ID of the retired resource to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/retiredResources/"
        f"{retired_resource_id}"
    )

    try:
        request = kms_v1.GetRetiredResourceRequest(name=name)
        response = client.get_retired_resource(request=request)
        print(f"Retrieved retired resource: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the retired resource exists and that the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetRetiredResource request failed for retired resource {retired_resource_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudkms_v1_keymanagementservice_retiredresource_get]