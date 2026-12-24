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

# [START discoveryengine_v1_usereventservice_purge_user_events]
from datetime import datetime, timedelta, timezone
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.UserEventServiceClient()


def purge_user_events(project_id: str, location_id: str, data_store_id: str) -> None:
    """Purges user events from a DataStore.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The geographic location of the DataStore (for example, 'global').
        data_store_id: ID of the DataStore (for example, 'example-datastore-id').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"
    )
    now = datetime.now(timezone.utc)
    start_time = (now - timedelta(days=1)).strftime("%Y-%m-%dT%H:%M:%SZ")
    end_time = now.strftime("%Y-%m-%dT%H:%M:%SZ")
    purge_filter = f'eventTime > "{start_time}" eventTime < "{end_time}"'

    request = discoveryengine_v1.PurgeUserEventsRequest(
        parent=parent,
        filter=purge_filter,
        force=True,
    )

    try:
        operation = client.purge_user_events(request=request)
        print(f"Waiting for operation {operation.operation.name} to complete...")
        response = operation.result()
        print(f"Purged user events count: {response.purge_count}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to purge user events for project={project_id}, "
            f"location={location_id}, data_store={data_store_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1_usereventservice_purge_user_events]