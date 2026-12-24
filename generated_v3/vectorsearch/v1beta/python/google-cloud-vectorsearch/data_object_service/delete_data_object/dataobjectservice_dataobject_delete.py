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

# [START vectorsearch_v1beta_dataobjectservice_dataobject_delete]
import sys

import google.api_core.exceptions
from google.cloud import vectorsearch_v1beta

client = vectorsearch_v1beta.DataObjectServiceClient()


def delete_data_object(
    project_id: str,
    location_id: str,
    collection_id: str,
    data_object_id: str,
) -> None:
    """Deletes a DataObject resource from a collection.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the collection is located.
        collection_id: The ID of the Collection containing the DataObject.
        data_object_id: The ID of the DataObject to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"collections/{collection_id}/dataObjects/{data_object_id}"
    )

    try:
        client.delete_data_object(name=name)
        print(f"Deleted data object: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteDataObject request failed for data object {data_object_id} "
            f"in collection {collection_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END vectorsearch_v1beta_dataobjectservice_dataobject_delete]