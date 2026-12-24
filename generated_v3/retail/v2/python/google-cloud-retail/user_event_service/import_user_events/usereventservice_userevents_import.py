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

# [START retail_v2_usereventservice_import_user_events]
import datetime
import sys

import google.api_core.exceptions
from google.cloud import retail_v2


def import_user_events(project_id: str, location_id: str, catalog_id: str) -> None:
    """Imports user events into a catalog using an inline source.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID for the Retail catalog, typically 'global'.
        catalog_id: The ID of the Retail catalog, such as 'default_catalog'.
    """
    client = retail_v2.UserEventServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    user_event = retail_v2.UserEvent(
        event_type="home-page-view",
        visitor_id="example-visitor-id",
        event_time=datetime.datetime.now(datetime.timezone.utc),
    )
    inline_source = retail_v2.UserEventInlineSource(user_events=[user_event])
    input_config = retail_v2.UserEventInputConfig(
        user_event_inline_source=inline_source
    )

    request = retail_v2.ImportUserEventsRequest(
        parent=parent,
        input_config=input_config,
    )

    try:
        operation = client.import_user_events(request=request)
        print(f"Waiting for operation {operation.operation.name} to complete...")
        response = operation.result()
        print("Import completed successfully.")
        print(f"Joined events count: {response.import_summary.joined_events_count}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ImportUserEvents failed for catalog {catalog_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2_usereventservice_import_user_events]