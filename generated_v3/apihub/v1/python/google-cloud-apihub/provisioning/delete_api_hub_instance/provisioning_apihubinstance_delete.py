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

# [START apihub_v1_provisioning_apihubinstance_delete]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ProvisioningClient(transport="rest")


def delete_api_hub_instance(
    project_id: str, location_id: str, api_hub_instance_id: str
) -> None:
    """Delete an API Hub instance.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        api_hub_instance_id: The ID of the ApiHubInstance to delete. This
          identifier may be caller-specified or server-generated at creation
          time; obtain it from an existing ApiHubInstance resource or via the
          LookupApiHubInstance method.
    """
    name = f"projects/{project_id}/locations/{location_id}/apiHubInstances/{api_hub_instance_id}"

    try:
        operation = client.delete_api_hub_instance(name=name)
        operation.result()
        print(f"Deleted API Hub instance: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete API Hub instance {api_hub_instance_id} "
            f"in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_provisioning_apihubinstance_delete]