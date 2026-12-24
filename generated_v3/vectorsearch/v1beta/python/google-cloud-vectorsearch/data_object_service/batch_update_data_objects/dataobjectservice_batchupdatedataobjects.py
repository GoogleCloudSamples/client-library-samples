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

# [START vectorsearch_v1beta_dataobjectservice_dataobjects_batchupdate]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1beta
from google.protobuf import field_mask_pb2


def batch_update_data_objects(
    project_id: str,
    location_id: str,
    collection_id: str,
    data_object_id: str,
) -> None:
    """Updates DataObjects in a collection in batches.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region (for example, 'us-central1').
        collection_id: The ID of the parent collection.
        data_object_id: The ID of the existing DataObject to update.
    """
    client = vectorsearch_v1beta.DataObjectServiceClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"
    )
    requests = [
        vectorsearch_v1beta.UpdateDataObjectRequest(
            data_object=vectorsearch_v1beta.DataObject(
                name=f"{parent}/dataObjects/{data_object_id}",
                data={"status": "updated"},
            ),
            update_mask=field_mask_pb2.FieldMask(paths=["data"]),
        )
    ]

    try:
        client.batch_update_data_objects(
            parent=parent,
            requests=requests,
        )
        print(f"Batch updated data objects in collection: {parent}")
        print(f"Updated data object ID: {data_object_id}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to batch update data objects in project={project_id} "
            f"location={location_id} collection={collection_id} "
            f"data_object={data_object_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END vectorsearch_v1beta_dataobjectservice_dataobjects_batchupdate]