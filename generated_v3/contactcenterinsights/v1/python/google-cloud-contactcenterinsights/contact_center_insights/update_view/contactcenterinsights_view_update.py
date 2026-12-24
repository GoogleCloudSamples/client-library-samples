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

# [START contactcenterinsights_v1_contactcenterinsights_view_update]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1
from google.protobuf import field_mask_pb2

client = contact_center_insights_v1.ContactCenterInsightsClient()


def update_view(project_id: str, location_id: str, view_id: str) -> None:
    """Updates the display name of a Contact Center Insights view.

    Args:
        project_id: The Google Cloud project ID where the Contact Center Insights view resides.
        location_id: The Google Cloud region or location ID where the view is provisioned.
        view_id: The server-generated ID of the Contact Center Insights view to update.
    """
    view = contact_center_insights_v1.View(
        name=f"projects/{project_id}/locations/{location_id}/views/{view_id}",
        display_name="Updated View Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_view(view=view, update_mask=update_mask)
        print(f"Updated view: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update view {view_id} in project {project_id} location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_view_update]