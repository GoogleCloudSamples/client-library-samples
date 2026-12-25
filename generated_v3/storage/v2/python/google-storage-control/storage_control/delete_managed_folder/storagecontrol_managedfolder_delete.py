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

# [START storage_v2_storagecontrol_managedfolder_delete]
import sys

from google.api_core import exceptions
from google.cloud import storage_control_v2


def delete_managed_folder(
    project_id: str, bucket_id: str, managed_folder_id: str
) -> None:
    """Deletes a managed folder from a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID.
        bucket_id: The Cloud Storage bucket ID.
        managed_folder_id: The ID or path of the managed folder.
    """
    client = storage_control_v2.StorageControlClient()

    # Cloud Storage bucket resource names use "_" as the project identifier
    # because bucket names are globally unique.
    name = f"projects/_/buckets/{bucket_id}/managedFolders/{managed_folder_id}"

    try:
        client.delete_managed_folder(name=name)
        print(f"Deleted managed folder: {name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteManagedFolder request failed for managed folder {managed_folder_id} in bucket {bucket_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storage_v2_storagecontrol_managedfolder_delete]