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

# [START storage_v2_storagecontrol_managedfolders_list]
import sys

import google.api_core.exceptions
from google.cloud import storage_control_v2


def list_managed_folders(project_id: str, bucket_id: str) -> None:
    """Lists managed folders in a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID.
        bucket_id: The ID of the Cloud Storage bucket.
    """
    client = storage_control_v2.StorageControlClient()

    parent = f"projects/_/buckets/{bucket_id}"

    try:
        request = storage_control_v2.ListManagedFoldersRequest(
            parent=parent,
        )
        page_result = client.list_managed_folders(request=request)

        for managed_folder in page_result:
            print(f"Managed folder: {managed_folder.name}")

    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListManagedFolders request failed for bucket {bucket_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storage_v2_storagecontrol_managedfolders_list]