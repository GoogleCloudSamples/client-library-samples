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

# [START apihub_v1_apihubcurate_curation_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubCurateClient(transport="rest")


def get_curation(project_id: str, location_id: str, curation_id: str) -> None:
    """Retrieve a curation resource from API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        curation_id: The ID of the curation resource to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/curations/{curation_id}"

    request = apihub_v1.GetCurationRequest(
        name=name,
    )

    try:
        response = client.get_curation(request=request)
        print(f"Create time: {response.create_time}")
        print(f"Curation name: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get curation '{curation_id}' in project '{project_id}' location '{location_id}': {e.message}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubcurate_curation_get]