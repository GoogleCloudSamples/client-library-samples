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

# [START vectorsearch_v1_vectorsearchservice_collection_create]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1


def create_collection(collection_id: str, project_id: str, location_id: str) -> None:
    """Creates a collection in Vector Search.

    Args:
        collection_id: A caller-chosen identifier for the Collection. Must be 1
          to 63 characters long and match '[a-z](?:[-a-z0-9]{0,61}[a-z0-9])?'.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (location) ID.
    """
    client = vectorsearch_v1.VectorSearchServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    collection = vectorsearch_v1.Collection(
        display_name="example-collection",
        vector_schema={
            "embedding": vectorsearch_v1.VectorField(
                dense_vector=vectorsearch_v1.DenseVectorField(dimensions=768)
            )
        },
    )

    try:
        operation = client.create_collection(
            parent=parent,
            collection_id=collection_id,
            collection=collection,
        )
        response = operation.result()
        print(f"Created collection: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create collection '{collection_id}' in project '{project_id}' and location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END vectorsearch_v1_vectorsearchservice_collection_create]