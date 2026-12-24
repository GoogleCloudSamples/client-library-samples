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

# [START netapp_v1_netapp_volume_delete]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def delete_volume(project_id: str, location_id: str, volume_id: str) -> None:
    """Deletes an existing NetApp volume.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) where the NetApp volume is located.
        volume_id: The ID of the NetApp volume to delete (caller-specified at volume creation time).
    """
    name = f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}"

    try:
        # DeleteVolume is a long-running operation; wait for it to complete.
        operation = client.delete_volume(name=name)
        operation.result()
        print(f"Deleted volume: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete volume {volume_id} in project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_volume_delete]