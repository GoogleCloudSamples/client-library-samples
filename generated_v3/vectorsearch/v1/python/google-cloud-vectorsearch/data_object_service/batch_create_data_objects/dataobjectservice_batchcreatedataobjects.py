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

# [START vectorsearch_v1_dataobjectservice_dataobjects_batchcreate]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1


def batch_create_data_objects(
    project_id: str, location_id: str, collection_id: str
) -> None:
    """Batch creates data objects in a Vector Search collection.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        collection_id: The ID of the Collection (for example, 'example-collection-id').
    """
    client = vectorsearch_v1.DataObjectServiceClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"
    )

    requests = [
        vectorsearch_v1.CreateDataObjectRequest(
            parent=parent,
            data_object_id="example-data-object-1",
            data_object=vectorsearch_v1.DataObject(
                vectors={
                    "embedding": vectorsearch_v1.Vector(
                        dense=vectorsearch_v1.DenseVector(values=[0.1, 0.2, 0.3])
                    )
                }
            ),
        ),
        vectorsearch_v1.CreateDataObjectRequest(
            parent=parent,
            data_object_id="example-data-object-2",
            data_object=vectorsearch_v1.DataObject(
                vectors={
                    "embedding": vectorsearch_v1.Vector(
                        dense=vectorsearch_v1.DenseVector(values=[0.4, 0.5, 0.6])
                    )
                }
            ),
        ),
    ]

    try:
        request = vectorsearch_v1.BatchCreateDataObjectsRequest(
            parent=parent,
            requests=requests,
        )
        response = client.batch_create_data_objects(request=request)
        print(f"Batch created {len(response.data_objects)} data objects.")
        for data_object in response.data_objects:
            print(f"Created data object: {data_object.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to batch create data objects in project={project_id} "
            f"location={location_id} collection={collection_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END vectorsearch_v1_dataobjectservice_dataobjects_batchcreate]