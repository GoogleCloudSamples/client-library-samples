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

# [START netapp_v1_netapp_storagepool_update]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1
from google.protobuf import field_mask_pb2

client = netapp_v1.NetAppClient()


def update_storage_pool(
    project_id: str, location_id: str, storage_pool_id: str
) -> None:
    """Updates the description of a NetApp storage pool.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the storage pool resides.
        storage_pool_id: The ID of the storage pool to update.
    """
    pool_name = f"projects/{project_id}/locations/{location_id}/storagePools/{storage_pool_id}"
    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    storage_pool = netapp_v1.StoragePool(
        name=pool_name,
        description="Updated description for the storage pool.",
    )

    request = netapp_v1.UpdateStoragePoolRequest(
        update_mask=update_mask,
        storage_pool=storage_pool,
    )

    try:
        operation = client.update_storage_pool(request=request)
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Capacity (GiB): {response.capacity_gib}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update storage pool {storage_pool_id!r} in project {project_id!r} location {location_id!r}: {exc}",
            file=sys.stderr,
        )
        raise


# [END netapp_v1_netapp_storagepool_update]