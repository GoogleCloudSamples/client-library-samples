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

# [START apihub_v1_apihubcurate_curations_list]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def list_curations(project_id: str, location_id: str) -> None:
    """List curations in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
    """
    client = apihub_v1.ApiHubCurateClient(transport="rest")

    parent = f"projects/{project_id}/locations/{location_id}"

    request = apihub_v1.ListCurationsRequest(
        parent=parent,
    )

    try:
        response = client.list_curations(request=request)
        count = 0
        for curation in response:
            count += 1
            print(f"Curation name: {curation.name}")
            print(f"Display name: {curation.display_name}")
        print(f"Total curations listed: {count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: list_curations failed for project_id={project_id}, location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubcurate_curations_list]