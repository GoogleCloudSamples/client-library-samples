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

# [START retail_v2alpha_usereventservice_collect_user_event]
import json
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.UserEventServiceClient()


def collect_user_event(project_id: str, location_id: str, catalog_id: str) -> None:
    """Collects a user event for the specified catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location for the catalog (usually 'global').
        catalog_id: The Retail catalog ID, typically 'default_catalog'.
    """
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
    user_event = json.dumps(
        {
            "eventType": "home-page-view",
            "visitorId": "example-visitor-123",
        }
    )

    request = retail_v2alpha.CollectUserEventRequest(
        parent=parent,
        user_event=user_event,
    )

    try:
        response = client.collect_user_event(request=request)
        print(f"Collected user event. Response content type: {response.content_type}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CollectUserEvent request failed for catalog {catalog_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_usereventservice_collect_user_event]