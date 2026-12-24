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

# [START retail_v2alpha_controlservice_control_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.ControlServiceClient()


def get_control(location_id: str, catalog_id: str, control_id: str, project_id: str) -> None:
    """Retrieves a Retail control resource.

    Args:
        location_id: The Google Cloud location ID (for example, 'global').
        catalog_id: The Retail catalog ID (for example, 'default_catalog').
        control_id: The ID of the Control to retrieve (4-63 characters, valid characters /[a-z][0-9]-_/).
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/controls/{control_id}"

    try:
        request = retail_v2alpha.GetControlRequest(name=name)
        response = client.get_control(request=request)
        print(f"Retrieved control: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetControl request failed for control {control_id} in project "
            f"{project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_controlservice_control_get]