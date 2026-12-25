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

# [START vectorsearch_v1_dataobjectservice_dataobjects_batchupdate]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1
from google.protobuf import field_mask_pb2

client = vectorsearch_v1.DataObjectServiceClient()


def batch_update_data_objects(
    project_id: str,
    location_id: str,
    collection_id: str,
    data_object_id: str,
) -> None:
    """Updates data objects in batch within a Vector Search collection.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the collection is located.
        collection_id: The ID of the collection containing the data objects.
        data_object_id: The ID of the data object to update.
    """
    parent = f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"
    requests = [
        vectorsearch_v1.UpdateDataObjectRequest(
            data_object=vectorsearch_v1.DataObject(
                name=f"{parent}/dataObjects/{data_object_id}",
                data={"title": "updated_title"},
            ),
            update_mask=field_mask_pb2.FieldMask(paths=["data"]),
        )
    ]

    try:
        response = client.batch_update_data_objects(
            parent=parent,
            requests=requests,
        )
        print(f"Batch updated data object {data_object_id} in collection {collection_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the collection and data object exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BatchUpdateDataObjects failed for data object {data_object_id} in collection {collection_id} (project {project_id}, location {location_id}): {e}",
            file=sys.stderr,
        )
# [END vectorsearch_v1_dataobjectservice_dataobjects_batchupdate]