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

# [START dataform_v1_dataform_foldertree_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def delete_folder_tree(
    project_id: str, location_id: str, folder_id: str, force: str
) -> None:
    """Deletes a Dataform folder tree and its contents.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        folder_id: Server-generated ID of the Dataform Folder.
        force: If set to true, linked configs within the hierarchy are also deleted.
    """
    name = f"projects/{project_id}/locations/{location_id}/folders/{folder_id}"

    force_bool = force.lower() == "true" if isinstance(force, str) else bool(force)

    request = dataform_v1.DeleteFolderTreeRequest(
        name=name,
        force=force_bool,
    )

    try:
        # DeleteFolderTree is a long-running operation
        operation = client.delete_folder_tree(request=request)
        operation.result()
        print(f"Deleted folder tree: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete folder tree for project_id={project_id} "
            f"location_id={location_id} folder_id={folder_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataform_v1_dataform_foldertree_delete]