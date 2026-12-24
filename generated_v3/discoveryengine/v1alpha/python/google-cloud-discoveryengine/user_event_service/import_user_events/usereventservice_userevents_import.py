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

# [START discoveryengine_v1alpha_usereventservice_import_user_events]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha
from google.protobuf import timestamp_pb2


def import_user_events(project_id: str, location_id: str, data_store_id: str) -> None:
    """Imports user events into a Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the data store is located (for example, 'global').
        data_store_id: The ID of the DataStore to import user events into.
    """
    client = discoveryengine_v1alpha.UserEventServiceClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"
    )

    event_time = timestamp_pb2.Timestamp()
    event_time.GetCurrentTime()

    user_event = discoveryengine_v1alpha.UserEvent(
        event_type="view-home-page",
        user_pseudo_id="example-user-pseudo-id",
        event_time=event_time,
    )

    inline_source = discoveryengine_v1alpha.ImportUserEventsRequest.InlineSource(
        user_events=[user_event]
    )

    request = discoveryengine_v1alpha.ImportUserEventsRequest(
        parent=parent,
        inline_source=inline_source,
    )

    try:
        operation = client.import_user_events(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        response = operation.result()
        print(f"Joined user events count: {response.joined_events_count}")
        print(f"Unjoined user events count: {response.unjoined_events_count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: import_user_events failed for project_id={project_id}, "
            f"location_id={location_id}, data_store_id={data_store_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_usereventservice_import_user_events]