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

# [START vectorsearch_v1_dataobjectservice_dataobject_delete]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1

client = vectorsearch_v1.DataObjectServiceClient()


def delete_data_object(
    project_id: str, location_id: str, collection_id: str, data_object_id: str
) -> None:
    """Deletes a DataObject from a Collection.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        collection_id: ID of the Collection (for example, 'example-collection-id').
        data_object_id: ID of the DataObject (for example, 'example-dataobject-id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"collections/{collection_id}/dataObjects/{data_object_id}"
    )

    try:
        client.delete_data_object(name=name)
        print(f"Deleted data object: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete data object {data_object_id} in "
            f"project={project_id}, location={location_id}, collection={collection_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END vectorsearch_v1_dataobjectservice_dataobject_delete]