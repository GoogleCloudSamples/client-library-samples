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

# [START retail_v2beta_usereventservice_write_user_event]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta


def write_user_event(project_id: str, location_id: str, catalog_id: str) -> None:
    """Writes a user event to the Retail catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID, such as 'global'.
        catalog_id: The catalog identifier, typically 'default_catalog'.
    """
    client = retail_v2beta.UserEventServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
    user_event = retail_v2beta.UserEvent(
        event_type="home-page-view",
        visitor_id="visitor-001",
    )
    request = retail_v2beta.WriteUserEventRequest(
        parent=parent,
        user_event=user_event,
    )

    try:
        response = client.write_user_event(request=request)
        print(f"Recorded user event: {response.event_type}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the catalog exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.InvalidArgument as exc:
        print(
            f"Error: Check that the user event fields and catalog path are valid: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: WriteUserEvent request failed for catalog {catalog_id} in location {location_id} of project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2beta_usereventservice_write_user_event]