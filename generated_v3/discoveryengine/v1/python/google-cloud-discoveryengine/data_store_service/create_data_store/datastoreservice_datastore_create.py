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

# [START discoveryengine_v1_datastoreservice_datastore_create]
import sys

from google.api_core import exceptions
from google.api_core.client_options import ClientOptions
from google.cloud import discoveryengine_v1


def create_data_store(
    project_id: str,
    collection_id: str,
    data_store_id: str,
    location_id: str = "global",
) -> None:
    """Creates a data store in Google Cloud Discovery Engine.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        collection_id: The ID of the collection (for example,
            'default_collection').
        data_store_id: The caller-chosen ID for the DataStore (for example,
            'example-data-store-id').
        location_id: The Google Cloud location (for example, 'global').
    """
    # Route regional requests to the location-specific endpoint
    client_options = (
        ClientOptions(
            api_endpoint=f"{location_id}-discoveryengine.googleapis.com"
        )
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1.DataStoreServiceClient(
        client_options=client_options
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/{collection_id}"
    )
    data_store = discoveryengine_v1.DataStore(
        display_name="Example Data Store",
        industry_vertical=discoveryengine_v1.IndustryVertical.GENERIC,
        solution_types=[discoveryengine_v1.SolutionType.SOLUTION_TYPE_SEARCH],
    )

    request = discoveryengine_v1.CreateDataStoreRequest(
        parent=parent,
        data_store=data_store,
        data_store_id=data_store_id,
    )

    try:
        # CreateDataStore is a long-running operation
        operation = client.create_data_store(request=request)
        response = operation.result()
        print(f"Created data store: {response.name}")
    except (
        exceptions.AlreadyExists,
        exceptions.InvalidArgument,
        exceptions.ResourceExhausted,
    ) as exc:
        print(
            f"error: failed to create data store '{data_store_id}' in "
            f"project '{project_id}', location '{location_id}', "
            f"collection '{collection_id}': {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_datastoreservice_datastore_create]