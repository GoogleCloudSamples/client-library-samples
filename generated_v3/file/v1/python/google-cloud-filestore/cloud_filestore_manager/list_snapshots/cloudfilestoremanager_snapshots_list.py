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

# [START file_v1_cloudfilestoremanager_snapshots_list]
import sys

import google.api_core.exceptions
from google.cloud import filestore_v1

client = filestore_v1.CloudFilestoreManagerClient()


def list_snapshots(project_id: str, location_id: str, instance_id: str) -> None:
    """Lists Filestore snapshots for an instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location (for example, 'us-central1-c') where the Filestore instance is located.
        instance_id: The ID of the Filestore instance (for example, 'example-instance').
    """
    parent = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    request = filestore_v1.ListSnapshotsRequest(
        parent=parent,
    )

    try:
        response = client.list_snapshots(request=request)
        for snapshot in response:
            print(f"Snapshot name: {snapshot.name}")
            print(f"Create time: {snapshot.create_time}")
            print(f"State: {snapshot.state.name}")
    except google.api_core.exceptions.GoogleAPIError as error:
        print(
            f"error: failed to list snapshots for project={project_id} location={location_id} instance={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END file_v1_cloudfilestoremanager_snapshots_list]