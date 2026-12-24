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

# [START netapp_v1_netapp_volume_create]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1


def create_volume(
    volume_id: str, project_id: str, location_id: str, storage_pool_id: str
) -> None:
    """Create a NetApp volume in an existing storage pool.

    Args:
        volume_id: The ID to use for the new volume.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the volume.
        storage_pool_id: The ID or resource name of the existing NetApp storage pool.
    """
    client = netapp_v1.NetAppClient()

    if "/" in storage_pool_id:
        storage_pool_id = storage_pool_id.strip("/").split("/")[-1]

    parent = f"projects/{project_id}/locations/{location_id}"

    volume = netapp_v1.Volume(
        share_name=f"share-{volume_id}",
        storage_pool=storage_pool_id,
        capacity_gib=100,
        protocols=[netapp_v1.Protocols.NFSV3],
    )

    try:
        operation = client.create_volume(
            parent=parent,
            volume_id=volume_id,
            volume=volume,
        )
        response = operation.result()
        print(f"Created volume: {response.name}")
        print(f"Capacity (GiB): {response.capacity_gib}")
        print(f"Create time: {response.create_time}")
        print(f"Share name: {response.share_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create volume {volume_id} in project={project_id} "
            f"location={location_id} storage_pool={storage_pool_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_volume_create]