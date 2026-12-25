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

# [START vectorsearch_v1beta_dataobjectsearchservice_batch_search_data_objects]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1beta

client = vectorsearch_v1beta.DataObjectSearchServiceClient()


def batch_search_data_objects(
    project_id: str, location_id: str, collection_id: str
) -> None:
    """Execute a batch search on data objects in a collection.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        collection_id: The ID of the Collection to search within (for example, 'example-collection-id').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"
    )

    query_vector = vectorsearch_v1beta.DenseVector(values=[0.1, 0.2, 0.3, 0.4])
    vector_search = vectorsearch_v1beta.VectorSearch(
        search_field="embedding",
        vector=query_vector,
    )
    searches = [vectorsearch_v1beta.Search(vector_search=vector_search)]

    try:
        request = vectorsearch_v1beta.BatchSearchDataObjectsRequest(
            parent=parent,
            searches=searches,
        )
        response = client.batch_search_data_objects(request=request)
        print(f"Batch search completed with {len(response.results)} responses.")
        for index, search_response in enumerate(response.results):
            print(f"Query {index} returned {len(search_response.results)} results.")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: batch_search_data_objects failed for project_id={project_id}, "
            f"location_id={location_id}, collection_id={collection_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END vectorsearch_v1beta_dataobjectsearchservice_batch_search_data_objects]