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

# [START netapp_v1_netapp_revert_volume]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def revert_volume(
    project_id: str, location_id: str, volume_id: str, snapshot_id: str
) -> None:
    """Reverts an existing NetApp volume to a specified snapshot.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the volume is located (for example, 'us-central1').
        volume_id: The resource ID of the volume to revert (for example, 'example-volume').
        snapshot_id: The snapshot resource ID of an existing snapshot to revert the volume to (for example, 'example-snapshot').
    """
    name = f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}"

    request = netapp_v1.RevertVolumeRequest(
        name=name,
        snapshot_id=snapshot_id,
    )

    try:
        operation = client.revert_volume(request=request)
        response = operation.result()
        print(f"Reverted volume: {response.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to revert volume {volume_id} in project {project_id}, "
            f"location {location_id} to snapshot {snapshot_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_revert_volume]