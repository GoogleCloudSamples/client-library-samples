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

# [START contactcenterinsights_v1_contactcenterinsights_views_list]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def list_views(project_id: str, location_id: str) -> None:
    """Lists views in Contact Center Insights.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = contact_center_insights_v1.ListViewsRequest(parent=parent)

    try:
        page_result = client.list_views(request=request)
        for view in page_result:
            print(f"View name: {view.name}")
            print(f"Display name: {view.display_name}")
            print(f"Filter value: {view.value}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListViews request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END contactcenterinsights_v1_contactcenterinsights_views_list]