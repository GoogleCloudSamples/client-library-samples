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

# [START dataform_v1beta1_dataform_foldertree_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def delete_folder_tree(project_id: str, location_id: str, folder_id: str) -> None:
    """Use the delete_folder_tree method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dataform folder is located.
        folder_id: The server-generated ID of the Dataform Folder to delete. Read this from an existing folder resource, such as the response from creating a folder or querying folder contents.
    """
    name = f"projects/{project_id}/locations/{location_id}/folders/{folder_id}"
    force = True

    request = dataform_v1beta1.DeleteFolderTreeRequest(
        name=name,
        force=force,
    )

    try:
        operation = client.delete_folder_tree(request=request)
        operation.result()
        print(f"Deleted folder tree: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteFolderTree request failed for folder {folder_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_foldertree_delete]