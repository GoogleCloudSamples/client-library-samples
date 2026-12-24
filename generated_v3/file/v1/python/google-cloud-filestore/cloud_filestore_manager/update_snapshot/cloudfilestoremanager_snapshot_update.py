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

# [START file_v1_cloudfilestoremanager_snapshot_update]
import sys

import google.api_core.exceptions
from google.cloud import filestore_v1
from google.protobuf import field_mask_pb2

client = filestore_v1.CloudFilestoreManagerClient()


def update_snapshot(
    project_id: str, location_id: str, instance_id: str, snapshot_id: str
) -> None:
    """Updates the description of an existing Filestore snapshot.

    Args:
        project_id: The ID of the Google Cloud project that contains the Filestore instance.
        location_id: The Google Cloud zone of the Filestore instance, for example 'us-central1-c'.
        instance_id: The caller-chosen resource ID of the existing Filestore instance.
        snapshot_id: The caller-chosen resource ID of the Filestore snapshot to update.
    """
    snapshot_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"instances/{instance_id}/snapshots/{snapshot_id}"
    )
    snapshot = filestore_v1.Snapshot(
        name=snapshot_name,
        description="Updated Filestore snapshot description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_snapshot(
            snapshot=snapshot,
            update_mask=update_mask,
        )
        print("Waiting for snapshot update operation to complete...")
        response = operation.result()
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Resource ID: {response.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update snapshot {snapshot_id} on instance "
            f"{instance_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END file_v1_cloudfilestoremanager_snapshot_update]