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

# [START storage_v2_storagecontrol_managedfolder_update]
import sys

import google.api_core.exceptions
from google.cloud import storage_control_v2
from google.protobuf import field_mask_pb2


def update_managed_folder(
    project_id: str, bucket_id: str, managed_folder_id: str
) -> None:
    """Updates a managed folder in a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID.
        bucket_id: The ID of the Cloud Storage bucket containing the managed folder.
        managed_folder_id: The ID of the managed folder, representing the folder
            path ending with a forward slash (for example, 'folder/').
    """
    client = storage_control_v2.StorageControlClient()

    managed_folder_name = (
        f"projects/_/buckets/{bucket_id}/managedFolders/{managed_folder_id}"
    )

    managed_folder = storage_control_v2.ManagedFolder(
        name=managed_folder_name,
        rapid_cache_config=storage_control_v2.ManagedFolder.RapidCacheConfig(),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["rapid_cache_config"])

    try:
        response = client.update_managed_folder(
            managed_folder=managed_folder,
            update_mask=update_mask,
        )
        print(f"Managed Folder Name: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Metageneration: {response.metageneration}")
        print(f"Update Time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to update managed folder {managed_folder_id} "
            f"in bucket {bucket_id} (project={project_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END storage_v2_storagecontrol_managedfolder_update]