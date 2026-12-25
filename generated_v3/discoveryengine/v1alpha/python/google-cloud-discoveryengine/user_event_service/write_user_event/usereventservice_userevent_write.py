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

# [START discoveryengine_v1alpha_usereventservice_write_user_event]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.UserEventServiceClient()


def write_user_event(project_id: str, location_id: str, data_store_id: str) -> None:
    """Writes a user event to the specified data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'global')
        data_store_id: ID of the DataStore (for example, 'example-datastore-id')
    """
    parent = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"

    user_event = discoveryengine_v1alpha.UserEvent(
        event_type="view-home-page",
        user_pseudo_id="visitor-123",
    )

    request = discoveryengine_v1alpha.WriteUserEventRequest(
        parent=parent,
        user_event=user_event,
    )

    try:
        response = client.write_user_event(request=request)
        print(f"User event recorded: {response.event_type}")
        print(f"User pseudo ID: {response.user_pseudo_id}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to write user event (project_id={project_id}, location_id={location_id}, data_store_id={data_store_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_usereventservice_write_user_event]