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

# [START netapp_v1_netapp_storagepool_delete]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def delete_storage_pool(
    project_id: str, location_id: str, storage_pool_id: str
) -> None:
    """Deletes a storage pool in Google Cloud NetApp Volumes.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) where the storage pool is located.
        storage_pool_id: The ID of the storage pool to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/storagePools/{storage_pool_id}"
    request = netapp_v1.DeleteStoragePoolRequest(name=name)

    try:
        # DeleteStoragePool is a long-running operation; wait for it to complete.
        operation = client.delete_storage_pool(request=request)
        operation.result()
        print(f"Deleted storage pool: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete storage pool {storage_pool_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END netapp_v1_netapp_storagepool_delete]