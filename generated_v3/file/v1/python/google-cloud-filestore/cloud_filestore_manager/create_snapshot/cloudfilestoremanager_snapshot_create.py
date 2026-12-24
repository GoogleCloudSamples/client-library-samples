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

# [START file_v1_cloudfilestoremanager_snapshot_create]
import sys

import google.api_core.exceptions
from google.cloud import filestore_v1

client = filestore_v1.CloudFilestoreManagerClient()


def create_snapshot(
    project_id: str, location_id: str, instance_id: str, snapshot_id: str
) -> None:
    """Create a snapshot of an existing Filestore instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the Filestore instance is located (for example, 'us-central1-c').
        instance_id: The ID of the existing Filestore instance to snapshot (for example, 'example-instance-id').
        snapshot_id: The client-assigned ID for the snapshot to create (for example, 'example-snapshot-id').
    """
    parent = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"
    snapshot = filestore_v1.Snapshot(
        description="Snapshot created for backup",
    )

    request = filestore_v1.CreateSnapshotRequest(
        parent=parent,
        snapshot_id=snapshot_id,
        snapshot=snapshot,
    )

    try:
        # CreateSnapshot is a long-running operation; wait for completion.
        operation = client.create_snapshot(request=request)
        response = operation.result()
        print(f"Created snapshot: {response.name}")
        print(f"Creation date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Snapshot state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create snapshot {snapshot_id} for instance {instance_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END file_v1_cloudfilestoremanager_snapshot_create]