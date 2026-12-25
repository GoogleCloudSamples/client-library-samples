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

# [START netapp_v1_netapp_volume_update]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1
from google.protobuf import field_mask_pb2

client = netapp_v1.NetAppClient()


def update_volume(project_id: str, location_id: str, volume_id: str) -> None:
    """Updates the description of an existing NetApp volume.

    Args:
        project_id: The Google Cloud project ID hosting the NetApp volume.
        location_id: The Google Cloud region where the volume is located.
        volume_id: The resource ID of an existing NetApp volume.
    """
    volume = netapp_v1.Volume(
        name=f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}",
        description="Updated volume description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_volume(
            volume=volume,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated volume: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update volume {volume_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_volume_update]