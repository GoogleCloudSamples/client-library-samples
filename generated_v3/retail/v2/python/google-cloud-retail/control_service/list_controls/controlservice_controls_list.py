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

# [START retail_v2_controlservice_controls_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2

client = retail_v2.ControlServiceClient()


def list_controls(location_id: str, catalog_id: str, project_id: str) -> None:
    """List controls defined in a Retail catalog.

    Args:
        location_id: The Google Cloud location (for example, 'global').
        catalog_id: The Retail catalog ID (for example, 'default_catalog').
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    request = retail_v2.ListControlsRequest(parent=parent)

    try:
        response = client.list_controls(request=request)
        for control in response:
            print(f"Control name: {control.name}")
            print(f"Display name: {control.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the catalog exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListControls request failed for catalog {catalog_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2_controlservice_controls_list]