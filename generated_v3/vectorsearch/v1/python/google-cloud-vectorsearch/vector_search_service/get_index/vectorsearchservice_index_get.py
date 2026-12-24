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

# [START vectorsearch_v1_vectorsearchservice_index_get]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1

client = vectorsearch_v1.VectorSearchServiceClient()


def get_index(
    project_id: str, location_id: str, collection_id: str, index_id: str
) -> None:
    """Retrieves a Vector Search index.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the index is located.
        collection_id: The ID of the parent collection.
        index_id: The ID of the index to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/{collection_id}/indexes/{index_id}"
    )

    request = vectorsearch_v1.GetIndexRequest(name=name)

    try:
        response = client.get_index(request=request)
        print(f"Index ID: {response.name}")
        if response.display_name:
            print(f"Display Name: {response.display_name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        print(
            f"Distance Metric: "
            f"{vectorsearch_v1.DistanceMetric(response.distance_metric).name}"
        )
        print(f"Index Field: {response.index_field}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to get index {index_id} in collection "
            f"{collection_id} (project={project_id}, location={location_id}): "
            f"{exc}",
            file=sys.stderr,
        )
        raise
# [END vectorsearch_v1_vectorsearchservice_index_get]