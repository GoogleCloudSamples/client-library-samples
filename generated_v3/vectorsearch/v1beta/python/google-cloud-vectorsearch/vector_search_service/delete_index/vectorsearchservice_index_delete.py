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

# [START vectorsearch_v1beta_vectorsearchservice_index_delete]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1beta

client = vectorsearch_v1beta.VectorSearchServiceClient()


def delete_index(
    project_id: str, location_id: str, collection_id: str, index_id: str
) -> None:
    """Deletes an index in Vector Search.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        collection_id: The identifier of the existing collection (for example, 'example-collection').
        index_id: The identifier of the index to delete (for example, 'example-index').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"collections/{collection_id}/indexes/{index_id}"
    )

    try:
        # DeleteIndex is a long-running operation; wait for it to complete.
        operation = client.delete_index(name=name)
        operation.result()
        print(f"Deleted index: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete index {index_id} in collection {collection_id}, "
            f"location {location_id}, project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END vectorsearch_v1beta_vectorsearchservice_index_delete]