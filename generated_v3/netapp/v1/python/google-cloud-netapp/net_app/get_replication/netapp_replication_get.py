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

# [START netapp_v1_netapp_replication_get]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def get_replication(
    project_id: str, location_id: str, volume_id: str, replication_id: str
) -> None:
    """Retrieves details of an existing NetApp replication relationship.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the NetApp volume and
          replication are located (for example, 'us-central1').
        volume_id: The ID of the parent NetApp volume (for example,
          'example-volume').
        replication_id: The ID of the replication relationship to retrieve (for
          example, 'example-replication').
    """
    name = f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}/replications/{replication_id}"

    request = netapp_v1.GetReplicationRequest(
        name=name,
    )

    try:
        response = client.get_replication(request=request)
        print(f"Replication name: {response.name}")
        print(f"Replication state: {response.state.name}")
        print(f"Replication schedule: {response.replication_schedule.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get replication '{replication_id}' for volume '{volume_id}', "
            f"location '{location_id}', project '{project_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_replication_get]