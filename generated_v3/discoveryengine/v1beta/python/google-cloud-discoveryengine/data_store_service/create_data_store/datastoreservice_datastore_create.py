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

# [START discoveryengine_v1beta_datastoreservice_datastore_create]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.DataStoreServiceClient()


def create_data_store(
    project_id: str, location_id: str, collection_id: str, data_store_id: str
) -> None:
    """Use the create_data_store method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the service is located (such as 'global').
        collection_id: The ID of the collection to which the data store belongs. Use 'default_collection' for the default collection.
        data_store_id: The caller-chosen unique identifier for the DataStore to create. Must conform to RFC-1034 standard with a length limit of 63 characters.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"
    )
    data_store = discoveryengine_v1beta.DataStore(
        display_name="Example Data Store",
        industry_vertical=discoveryengine_v1beta.IndustryVertical.GENERIC,
        solution_types=[discoveryengine_v1beta.SolutionType.SOLUTION_TYPE_SEARCH],
        content_config=discoveryengine_v1beta.DataStore.ContentConfig.CONTENT_REQUIRED,
    )

    try:
        operation = client.create_data_store(
            parent=parent,
            data_store=data_store,
            data_store_id=data_store_id,
        )
        response = operation.result()
        print(f"Created data store: {response.name}")
    except google.api_core.exceptions.AlreadyExists as exc:
        print(
            f"Error: Check that the data store ID is unique: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the parent collection and location exist: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: CreateDataStore failed for data store {data_store_id} in"
            f" project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END discoveryengine_v1beta_datastoreservice_datastore_create]