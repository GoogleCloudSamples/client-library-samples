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

# [START apihub_v1_provisioning_lookup_api_hub_instance]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ProvisioningClient(transport="rest")


def lookup_api_hub_instance(project_id: str, location_id: str) -> None:
    """Looks up an API Hub instance in a specified Google Cloud project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where Api Hub is deployed (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = apihub_v1.LookupApiHubInstanceRequest(parent=parent)

    try:
        response = client.lookup_api_hub_instance(request=request)
        if response.api_hub_instance:
            print(f"Found API Hub instance: {response.api_hub_instance.name}")
        else:
            print(f"No API Hub instance provisioned in {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to look up API Hub instance for project_id={project_id}, location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_provisioning_lookup_api_hub_instance]