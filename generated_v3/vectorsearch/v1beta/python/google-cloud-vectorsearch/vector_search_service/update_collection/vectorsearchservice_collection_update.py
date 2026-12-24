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

# [START vectorsearch_v1beta_vectorsearchservice_collection_update]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1beta
from google.protobuf import field_mask_pb2

client = vectorsearch_v1beta.VectorSearchServiceClient()


def update_collection(project_id: str, location_id: str, collection_id: str) -> None:
    """Updates an existing Vector Search collection.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the collection is located.
        collection_id: The caller-chosen ID of the existing collection to update.
    """
    collection = vectorsearch_v1beta.Collection(
        name=f"projects/{project_id}/locations/{location_id}/collections/{collection_id}",
        display_name="Updated Example Collection",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        # UpdateCollection is a long-running operation.
        operation = client.update_collection(
            collection=collection,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated collection: {response.name}")
        print(f"Creation date: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"Update time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update collection {collection_id} in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END vectorsearch_v1beta_vectorsearchservice_collection_update]