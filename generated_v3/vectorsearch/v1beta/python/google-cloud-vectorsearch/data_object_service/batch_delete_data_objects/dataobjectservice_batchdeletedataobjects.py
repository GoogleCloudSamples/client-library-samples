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

# [START vectorsearch_v1beta_dataobjectservice_dataobjects_batchdelete]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1beta


def batch_delete_data_objects(
    project_id: str, location_id: str, collection_id: str, data_object_id: str
) -> None:
    """Deletes data objects in a batch from a collection.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        collection_id: The ID of the Collection (for example,
          'example-collection-id').
        data_object_id: The ID of the DataObject to delete.
    """
    client = vectorsearch_v1beta.DataObjectServiceClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"
    )
    requests = [
        vectorsearch_v1beta.DeleteDataObjectRequest(
            name=f"{parent}/dataObjects/{data_object_id}"
        )
    ]

    try:
        client.batch_delete_data_objects(
            parent=parent,
            requests=requests,
        )
        print(f"Batch deleted data objects in collection: {parent}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: batch_delete_data_objects failed for project_id={project_id}, "
            f"location_id={location_id}, collection_id={collection_id}, "
            f"data_object_id={data_object_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END vectorsearch_v1beta_dataobjectservice_dataobjects_batchdelete]