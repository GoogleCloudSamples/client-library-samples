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

# [START discoveryengine_v1_usereventservice_import_user_events]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.UserEventServiceClient()


def import_user_events(
    project_id: str, location_id: str, collection_id: str, data_store_id: str
) -> None:
    """Imports user events into a data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        collection_id: ID of the Collection (for example, 'example-collection-id')
        data_store_id: ID of the DataStore (for example, 'example-datastore-id')
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/{collection_id}/dataStores/{data_store_id}"
    )

    user_event = discoveryengine_v1.UserEvent(
        event_type="view-home-page",
        user_pseudo_id="example-visitor-1",
    )

    inline_source = discoveryengine_v1.ImportUserEventsRequest.InlineSource(
        user_events=[user_event]
    )

    request = discoveryengine_v1.ImportUserEventsRequest(
        parent=parent,
        inline_source=inline_source,
    )

    try:
        operation = client.import_user_events(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        response = operation.result()
        print(f"Import completed successfully.")
        print(f"Joined events count: {response.joined_events_count}")
        print(f"Unjoined events count: {response.unjoined_events_count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to import user events for project_id={project_id}, "
            f"location_id={location_id}, collection_id={collection_id}, "
            f"data_store_id={data_store_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1_usereventservice_import_user_events]