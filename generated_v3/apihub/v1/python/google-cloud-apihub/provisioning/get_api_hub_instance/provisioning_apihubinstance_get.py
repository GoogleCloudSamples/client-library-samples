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

# [START apihub_v1_provisioning_apihubinstance_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def get_api_hub_instance(
    project_id: str, location_id: str, api_hub_instance_id: str
) -> None:
    """Retrieves an API Hub instance.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        api_hub_instance_id: The ID of the API Hub instance (for example,
          'example-instance-id'). This identifier is defined at instance
          creation and can be obtained via LookupApiHubInstance.
    """
    client = apihub_v1.ProvisioningClient(transport="rest")

    name = (
        f"projects/{project_id}/locations/{location_id}/apiHubInstances/"
        f"{api_hub_instance_id}"
    )

    try:
        response = client.get_api_hub_instance(name=name)
        print(f"Create time: {response.create_time}")
        print(f"Instance name: {response.name}")
        print(f"Instance state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get API Hub instance {api_hub_instance_id} "
            f"in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_provisioning_apihubinstance_get]