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

# [START netapp_v1_netapp_snapshot_create]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def create_snapshot(
    project_id: str, location_id: str, volume_id: str, snapshot_id: str
) -> None:
    """Creates a snapshot for a Google Cloud NetApp Volume.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the NetApp volume is located (for example, 'us-central1').
        volume_id: The ID of the existing NetApp Volume to create a snapshot of (for example, 'example-volume').
        snapshot_id: ID of the snapshot to create. Must be unique within the parent resource, contain only letters, numbers, and hyphens, start with a letter, end with a letter or number, and not exceed 63 characters (for example, 'example-snapshot').
    """
    parent = f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}"
    snapshot = netapp_v1.Snapshot(
        description="Point-in-time volume snapshot",
    )

    request = netapp_v1.CreateSnapshotRequest(
        parent=parent,
        snapshot=snapshot,
        snapshot_id=snapshot_id,
    )

    try:
        operation = client.create_snapshot(request=request)
        response = operation.result()
        print(f"Snapshot created successfully: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create snapshot {snapshot_id} in {parent}: {error}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_snapshot_create]