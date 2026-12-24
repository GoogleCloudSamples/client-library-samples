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

# [START retail_v2_controlservice_control_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2

client = retail_v2.ControlServiceClient()


def get_control(location_id: str, catalog_id: str, control_id: str, project_id: str) -> None:
    """Retrieves metadata and configuration details for an existing Retail Control.

    Args:
        location_id: The Google Cloud location (for example, 'global').
        catalog_id: The Retail catalog ID (for example, 'default_catalog').
        control_id: The caller-assigned ID of the Control to retrieve (for example, 'example_search_control').
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/controls/{control_id}"

    request = retail_v2.GetControlRequest(name=name)

    try:
        response = client.get_control(request=request)
        print(f"Retrieved control: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Solution types: {response.solution_types}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetControl request failed for control {control_id} in catalog {catalog_id}, location {location_id}, project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2_controlservice_control_get]