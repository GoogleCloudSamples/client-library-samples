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

# [START netapp_v1_netapp_switch_active_replica_zone]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def switch_active_replica_zone(
    project_id: str, location_id: str, storage_pool_id: str
) -> None:
    """Switches the active and replica zones for a regional storage pool.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the regional storage pool resides.
        storage_pool_id: The identifier of the regional storage pool to switch active and replica zones.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/storagePools/{storage_pool_id}"
    )

    try:
        # SwitchActiveReplicaZone is a long-running operation.
        request = netapp_v1.SwitchActiveReplicaZoneRequest(name=name)
        operation = client.switch_active_replica_zone(request=request)
        response = operation.result(timeout=1800)

        print(f"Switched active replica zone for storage pool: {response.name}")
        print(f"Creation time: {response.create_time}")
        print(f"Active zone: {response.zone}")
        print(f"Replica zone: {response.replica_zone}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to switch active replica zone for storage pool "
            f"{storage_pool_id} in project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_switch_active_replica_zone]