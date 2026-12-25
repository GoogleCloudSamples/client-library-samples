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

# [START vectorsearch_v1beta_dataobjectsearchservice_dataobjects_search]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1beta

client = vectorsearch_v1beta.DataObjectSearchServiceClient()


def search_data_objects(project_id: str, location_id: str, collection_id: str) -> None:
    """Searches data objects in a Vector Search collection.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        collection_id: ID of the Collection (for example, 'example-collection-id').
    """
    parent = f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"
    vector_search = vectorsearch_v1beta.VectorSearch(
        search_field="embedding",
        vector=vectorsearch_v1beta.DenseVector(values=[0.1, 0.2, 0.3]),
    )

    request = vectorsearch_v1beta.SearchDataObjectsRequest(
        parent=parent,
        vector_search=vector_search,
    )

    try:
        response = client.search_data_objects(request=request)
        print("Search results received:")
        for result in response.results:
            print(result)
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to search data objects in project={project_id}, "
            f"location={location_id}, collection={collection_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END vectorsearch_v1beta_dataobjectsearchservice_dataobjects_search]