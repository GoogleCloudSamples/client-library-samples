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

# [START discoveryengine_v1alpha_usereventservice_collect_user_event]
import json
import sys
import urllib.parse

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.UserEventServiceClient()


def collect_user_event(project_id: str, location_id: str, data_store_id: str) -> None:
    """Collects a user event using the UserEventService.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'global').
        data_store_id: ID of the DataStore (for example, 'example-datastore-id').
    """
    user_event_payload = {
        "eventType": "search",
        "userPseudoId": "example-user",
        "searchInfo": {"searchQuery": "example query"},
    }
    user_event = urllib.parse.quote(json.dumps(user_event_payload))
    parent = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"

    request = discoveryengine_v1alpha.CollectUserEventRequest(
        parent=parent,
        user_event=user_event,
    )

    try:
        response = client.collect_user_event(request=request)
        print(f"Collected user event: {response.content_type}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to collect user event for project_id={project_id}, "
            f"location_id={location_id}, data_store_id={data_store_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_usereventservice_collect_user_event]