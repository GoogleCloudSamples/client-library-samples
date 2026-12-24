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

# [START retail_v2alpha_usereventservice_import_user_events]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha
from google.protobuf import timestamp_pb2

client = retail_v2alpha.UserEventServiceClient()


def import_user_events(project_id: str, location_id: str, catalog_id: str) -> None:
    """Import user events into a catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location of the catalog.
        catalog_id: The Retail catalog ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    current_time = timestamp_pb2.Timestamp()
    current_time.GetCurrentTime()

    user_event = retail_v2alpha.UserEvent(
        event_type="home-page-view",
        visitor_id="visitor1",
        event_time=current_time,
    )
    inline_source = retail_v2alpha.UserEventInlineSource(
        user_events=[user_event]
    )
    input_config = retail_v2alpha.UserEventInputConfig(
        user_event_inline_source=inline_source
    )

    try:
        operation = client.import_user_events(
            request=retail_v2alpha.ImportUserEventsRequest(
                parent=parent,
                input_config=input_config,
            )
        )
        print(f"Waiting for import operation to complete: {operation.operation.name}")
        response = operation.result()
        print(f"Import operation finished successfully: {response.import_summary}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ImportUserEvents operation failed for catalog {catalog_id} in project {project_id} (location {location_id}): {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_usereventservice_import_user_events]