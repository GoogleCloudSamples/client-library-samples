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

# [START netapp_v1_netapp_hostgroup_delete]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def delete_host_group(location_id: str, host_group_id: str, project_id: str) -> None:
    """Deletes a NetApp host group resource.

    Args:
        location_id: The Google Cloud location/region of the host group.
        host_group_id: The ID of the host group to delete.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/hostGroups/{host_group_id}"

    try:
        operation = client.delete_host_group(name=name)
        operation.result()
        print(f"Host group deleted: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete host group {host_group_id} in location {location_id} for project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_hostgroup_delete]