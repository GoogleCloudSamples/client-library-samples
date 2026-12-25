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

# [START retail_v2alpha_usereventservice_write_user_event]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.UserEventServiceClient()


def write_user_event(project_id: str, location_id: str, catalog_id: str) -> None:
    """Writes a user event to the specified catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location of the catalog.
        catalog_id: The Retail catalog ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
    user_event = retail_v2alpha.UserEvent(
        event_type="home-page-view",
        visitor_id="visitor1",
        uri="https://example.com",
    )

    request = retail_v2alpha.WriteUserEventRequest(
        parent=parent,
        user_event=user_event,
    )

    try:
        response = client.write_user_event(request=request)
        print(f"Recorded event type: {response.event_type}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Verify that the user event fields and parent path are valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: WriteUserEvent failed for catalog {catalog_id} in project {project_id} (location {location_id}): {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_usereventservice_write_user_event]