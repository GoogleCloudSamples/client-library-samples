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

# [START netapp_v1_netapp_storagepool_get]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def get_storage_pool(project_id: str, location_id: str, storage_pool_id: str) -> None:
    """Retrieves an existing NetApp storage pool.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) of the storage pool.
        storage_pool_id: The ID of the storage pool.
    """
    name = client.storage_pool_path(project_id, location_id, storage_pool_id)

    request = netapp_v1.GetStoragePoolRequest(
        name=name,
    )

    try:
        response = client.get_storage_pool(request=request)
        print(f"Storage pool name: {response.name}")
        print(f"Capacity in GiB: {response.capacity_gib}")
        print(f"Service level: {response.service_level}")
        print(f"State: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get storage pool {storage_pool_id} in "
            f"project={project_id} location={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_storagepool_get]