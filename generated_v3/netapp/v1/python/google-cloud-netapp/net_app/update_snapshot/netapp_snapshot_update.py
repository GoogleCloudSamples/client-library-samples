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

# [START netapp_v1_netapp_snapshot_update]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1
from google.protobuf import field_mask_pb2


def update_snapshot(
    project_id: str, location_id: str, volume_id: str, snapshot_id: str
) -> None:
    """Updates an existing NetApp snapshot description.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The NetApp Files location (region) where the volume and snapshot reside.
        volume_id: The caller-chosen resource ID of the parent NetApp volume.
        snapshot_id: The caller-chosen resource ID of the snapshot to update.
    """
    client = netapp_v1.NetAppClient()
    snapshot_name = client.snapshot_path(
        project_id, location_id, volume_id, snapshot_id
    )

    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    snapshot = netapp_v1.Snapshot(
        name=snapshot_name,
        description="Updated snapshot description",
    )

    try:
        operation = client.update_snapshot(
            update_mask=update_mask,
            snapshot=snapshot,
        )
        response = operation.result()
        print(f"Updated snapshot: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update snapshot project_id={project_id} "
            f"location_id={location_id} volume_id={volume_id} "
            f"snapshot_id={snapshot_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_snapshot_update]