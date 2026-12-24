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

# [START contactcenterinsights_v1_contactcenterinsights_settings_get]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def get_settings(project_id: str, location_id: str) -> None:
    """Retrieves project-level settings for Contact Center Insights.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/settings"

    try:
        response = client.get_settings(name=name)
        print(f"Retrieved settings: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the settings exist and that the project ID"
            f" and location ID are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetSettings request failed for settings {name} in"
            f" project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END contactcenterinsights_v1_contactcenterinsights_settings_get]