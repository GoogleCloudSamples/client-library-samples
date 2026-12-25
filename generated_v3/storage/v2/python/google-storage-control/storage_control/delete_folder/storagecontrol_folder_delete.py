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

# [START storage_v2_storagecontrol_folder_delete]
import sys

import google.api_core.exceptions
from google.cloud import storage_control_v2


def delete_folder(project_id: str, bucket_id: str, folder_id: str) -> None:
    """Deletes an empty folder in a hierarchical namespace enabled bucket.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project').
        bucket_id: The hierarchical namespace enabled bucket name (for example, 'example-bucket').
        folder_id: The folder path (for example, 'example-folder/').
    """
    client = storage_control_v2.StorageControlClient()

    # StorageControl resource names use "_" as the project segment.
    name = client.folder_path(project="_", bucket=bucket_id, folder=folder_id)
    request = storage_control_v2.DeleteFolderRequest(name=name)

    try:
        # A folder must be empty before deletion.
        client.delete_folder(request=request)
        print(f"Deleted folder: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete folder (project_id={project_id}, bucket_id={bucket_id}, folder_id={folder_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END storage_v2_storagecontrol_folder_delete]