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

# [START file_v1_cloudfilestoremanager_snapshot_delete]
import sys

import google.api_core.exceptions
from google.cloud import filestore_v1

client = filestore_v1.CloudFilestoreManagerClient()


def delete_snapshot(
    project_id: str, location_id: str, instance_id: str, snapshot_id: str
) -> None:
    """Use the delete_snapshot method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud zone where the Filestore instance is located (for example, 'us-central1-c').
        instance_id: The caller-chosen identifier of the Filestore instance hosting the snapshot (for example, 'example-instance').
        snapshot_id: The caller-chosen identifier of the Filestore snapshot to delete (for example, 'example-snapshot'). Version aliases are not permitted.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/instances/"
        f"{instance_id}/snapshots/{snapshot_id}"
    )

    try:
        operation = client.delete_snapshot(name=name)
        # Wait for the long-running operation to complete.
        operation.result()
        print(f"Deleted snapshot: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete snapshot {snapshot_id} in instance "
            f"{instance_id} (project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END file_v1_cloudfilestoremanager_snapshot_delete]