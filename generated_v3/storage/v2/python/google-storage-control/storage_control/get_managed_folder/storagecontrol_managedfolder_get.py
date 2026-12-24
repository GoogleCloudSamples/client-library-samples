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

# [START storage_v2_storagecontrol_managedfolder_get]
import sys

import google.api_core.exceptions
from google.cloud import storage_control_v2


def get_managed_folder(
    project_id: str, bucket_id: str, managed_folder_id: str
) -> None:
    """Retrieves metadata for a managed folder in Cloud Storage.

    Args:
        project_id: The Google Cloud project ID.
        bucket_id: The ID of the Cloud Storage bucket containing the managed folder.
        managed_folder_id: The ID or path of the managed folder within the bucket.
    """
    client = storage_control_v2.StorageControlClient()

    if not managed_folder_id.endswith("/"):
        managed_folder_id = f"{managed_folder_id}/"

    # Cloud Storage bucket resources use '_' as the project identifier in Storage Control resource names.
    name = f"projects/_/buckets/{bucket_id}/managedFolders/{managed_folder_id}"

    request = storage_control_v2.GetManagedFolderRequest(name=name)

    try:
        response = client.get_managed_folder(request=request)
        print(f"Retrieved managed folder: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetManagedFolder request failed for managed folder {managed_folder_id} in bucket {bucket_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storage_v2_storagecontrol_managedfolder_get]