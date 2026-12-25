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

# [START discoveryengine_v1_usereventservice_collect_user_event]
import json
import sys
import urllib.parse

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.UserEventServiceClient()


def collect_user_event(project_id: str, location_id: str, data_store_id: str) -> None:
    """Use the collect_user_event method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        data_store_id: The ID of the DataStore (for example, 'default_data_store').
    """
    raw_user_event = json.dumps(
        {
            "eventType": "view-home-page",
            "userPseudoId": "example-visitor-123",
        }
    )
    user_event = urllib.parse.quote(raw_user_event)
    parent = (
        f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"
    )

    request = discoveryengine_v1.CollectUserEventRequest(
        parent=parent,
        user_event=user_event,
    )

    try:
        response = client.collect_user_event(request=request)
        print(f"Content type: {response.content_type}")
        print(f"Response size: {len(response.data)} bytes")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: collect_user_event failed for project_id={project_id}, "
            f"location_id={location_id}, data_store_id={data_store_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_usereventservice_collect_user_event]