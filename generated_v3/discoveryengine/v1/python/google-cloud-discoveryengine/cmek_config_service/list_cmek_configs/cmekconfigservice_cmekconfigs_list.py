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

# [START discoveryengine_v1_cmekconfigservice_cmekconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1


def list_cmek_configs(project_id: str, location_id: str) -> None:
    """List CMEK configurations in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the service is located
            (such as 'global', 'us', or 'eu').
    """
    client = discoveryengine_v1.CmekConfigServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    request = discoveryengine_v1.ListCmekConfigsRequest(parent=parent)

    try:
        response = client.list_cmek_configs(request=request)
        for cmek_config in response.cmek_configs:
            print(f"CMEK config name: {cmek_config.name}")
            print(f"KMS key: {cmek_config.kms_key}")

        if not response.cmek_configs:
            print(f"No CMEK configurations found in location {location_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the location exists and the project ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListCmekConfigs request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END discoveryengine_v1_cmekconfigservice_cmekconfigs_list]