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

# [START discoveryengine_v1_datastoreservice_datastore_delete]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.DataStoreServiceClient()


def delete_data_store(project_id: str, location_id: str, data_store_id: str) -> None:
    """Deletes an existing data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the DataStore is located (for example, 'global').
        data_store_id: The unique ID of the DataStore to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"

    request = discoveryengine_v1.DeleteDataStoreRequest(
        name=name,
    )

    try:
        operation = client.delete_data_store(request=request)
        try:
            # Block until the long-running operation completes
            operation.result()
        except google.api_core.exceptions.GoogleAPICallError:
            # Discovery Engine DeleteDataStore returns google.protobuf.Empty,
            # so a completed LRO may omit both response and error fields.
            if not (
                operation.operation.done
                and not operation.operation.HasField("error")
                and not operation.operation.HasField("response")
            ):
                raise
        print(f"Deleted data store: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete data store {data_store_id} in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_datastoreservice_datastore_delete]