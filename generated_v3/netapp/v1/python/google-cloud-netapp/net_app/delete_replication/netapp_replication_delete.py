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

# [START netapp_v1_netapp_replication_delete]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1


def delete_replication(
    project_id: str, location_id: str, volume_id: str, replication_id: str
) -> None:
    """Delete a NetApp replication.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the replication is located (for example, 'us-central1').
        volume_id: ID of the Volume (for example, 'example-volume-id').
        replication_id: ID of the Replication (for example, 'example-replication-id').
    """
    client = netapp_v1.NetAppClient()
    name = f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}/replications/{replication_id}"

    try:
        operation = client.delete_replication(name=name)
        operation.result()
        print(f"Deleted replication: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete replication {replication_id} in project {project_id}, "
            f"location {location_id}, volume {volume_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END netapp_v1_netapp_replication_delete]