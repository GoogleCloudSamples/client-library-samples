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

# [START retail_v2beta_usereventservice_import_user_events]
import datetime
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.UserEventServiceClient()


def import_user_events(project_id: str, location_id: str, catalog_id: str) -> None:
    """Use the import_user_events method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        catalog_id: The ID of the Retail catalog (for example, 'default_catalog').
    """
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    user_event = retail_v2beta.UserEvent(
        event_type="home-page-view",
        visitor_id="visitor_0",
        event_time=datetime.datetime.now(datetime.timezone.utc),
    )
    inline_source = retail_v2beta.UserEventInlineSource(
        user_events=[user_event]
    )
    input_config = retail_v2beta.UserEventInputConfig(
        user_event_inline_source=inline_source
    )

    request = retail_v2beta.ImportUserEventsRequest(
        parent=parent,
        input_config=input_config,
    )

    try:
        operation = client.import_user_events(request=request)
        response = operation.result()
        print(f"Operation completed: {operation.operation.name}")
        print(f"Joined events count: {response.import_summary.joined_events_count}")
        print(f"Unjoined events count: {response.import_summary.unjoined_events_count}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ImportUserEvents request failed for catalog {catalog_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_usereventservice_import_user_events]