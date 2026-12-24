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

# [START netapp_v1_netapp_replication_update]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1
from google.protobuf import field_mask_pb2

client = netapp_v1.NetAppClient()


def update_replication(
    project_id: str, location_id: str, volume_id: str, replication_id: str
) -> None:
    """Updates the description of an existing NetApp replication.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Cloud region or location where the NetApp volume and replication reside.
        volume_id: The resource ID of the parent NetApp Volume.
        replication_id: The resource ID of the NetApp Replication to update.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    replication = netapp_v1.Replication(
        name=f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}/replications/{replication_id}",
        description="Updated description for replication resource.",
    )

    try:
        operation = client.update_replication(
            update_mask=update_mask,
            replication=replication,
        )
        response = operation.result()
        print(f"Updated replication: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update replication {replication_id} for volume {volume_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_replication_update]