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

# [START netapp_v1_netapp_snapshot_get]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def get_snapshot(
    project_id: str, location_id: str, volume_id: str, snapshot_id: str
) -> None:
    """Retrieve details of a NetApp snapshot.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        volume_id: ID of the Volume (for example, 'example-volume-id').
        snapshot_id: ID of the Snapshot (for example, 'example-snapshot-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}/snapshots/{snapshot_id}"

    request = netapp_v1.GetSnapshotRequest(
        name=name,
    )

    try:
        response = client.get_snapshot(request=request)
        print(f"Snapshot retrieved: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve snapshot {snapshot_id} in volume {volume_id} "
            f"(project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END netapp_v1_netapp_snapshot_get]