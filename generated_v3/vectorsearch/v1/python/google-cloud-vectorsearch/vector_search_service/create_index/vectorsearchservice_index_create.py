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

# [START vectorsearch_v1_vectorsearchservice_index_create]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1

client = vectorsearch_v1.VectorSearchServiceClient()


def create_index(project_id: str, location_id: str, collection_id: str, index_id: str) -> None:
    """Creates an Index in a Vector Search Collection.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        collection_id: The ID of the parent Collection. Must refer to an existing Collection resource.
        index_id: The caller-chosen ID of the Index to create (for example, 'example-index'). Must be 1-63 characters, match regex '^[a-z](?:[-a-z0-9]{0,61}[a-z0-9])?$', and comply with RFC 1035.
    """
    parent = f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"
    index = vectorsearch_v1.Index(
        display_name="Sample Vector Index",
        index_field="embedding",
        distance_metric=vectorsearch_v1.DistanceMetric.COSINE_DISTANCE,
    )

    try:
        operation = client.create_index(
            parent=parent,
            index_id=index_id,
            index=index,
        )
        response = operation.result(timeout=1800)
        print(f"Created index: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Distance Metric: {response.distance_metric.name}")
        print(f"Index Field: {response.index_field}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create index '{index_id}' in collection '{collection_id}' "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END vectorsearch_v1_vectorsearchservice_index_create]