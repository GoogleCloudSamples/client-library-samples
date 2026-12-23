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

# [START netapp_v1_netapp_volumes_list]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def list_volumes(project_id: str, location_id: str) -> None:
    """Lists NetApp volumes in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = netapp_v1.ListVolumesRequest(
        parent=parent,
    )

    try:
        response = client.list_volumes(request=request)
        for volume in response:
            print(f"Volume name: {volume.name}")
            print(f"Create time: {volume.create_time}")
            print(f"Capacity GiB: {volume.capacity_gib}")
            print(f"State: {volume.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list NetApp volumes in project={project_id}, location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_volumes_list]