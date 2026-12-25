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

# [START file_v1_cloudfilestoremanager_snapshot_get]
import sys

import google.api_core.exceptions
from google.cloud import filestore_v1

client = filestore_v1.CloudFilestoreManagerClient()


def get_snapshot(
    project_id: str, location_id: str, instance_id: str, snapshot_id: str
) -> None:
    """Retrieve details of a Filestore snapshot.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        location_id: The Google Cloud location (zone) of the Filestore instance
            (for example, 'us-central1-c').
        instance_id: The ID of the Filestore instance that hosts the snapshot
            (for example, 'example-instance-id').
        snapshot_id: The ID of the snapshot to retrieve (for example,
            'example-snapshot-id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/instances/{instance_id}/snapshots/{snapshot_id}"
    )

    request = filestore_v1.GetSnapshotRequest(name=name)

    try:
        response = client.get_snapshot(request=request)
        print(f"Snapshot name: {response.name}")
        print(f"Creation time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Filesystem used (bytes): {response.filesystem_used_bytes}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get snapshot '{snapshot_id}' in instance '{instance_id}' "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END file_v1_cloudfilestoremanager_snapshot_get]