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

# [START gkebackup_v1_backupforgke_restoreplan_update]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1
from google.protobuf import field_mask_pb2

client = gke_backup_v1.BackupForGKEClient()


def update_restore_plan(project_id: str, location_id: str, restore_plan_id: str) -> None:
    """Updates the description of an existing Backup for GKE RestorePlan.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the RestorePlan (for example, 'us-central1').
        restore_plan_id: The ID of the RestorePlan to update.
    """
    restore_plan_name = (
        f"projects/{project_id}/locations/{location_id}/restorePlans/{restore_plan_id}"
    )
    restore_plan = gke_backup_v1.RestorePlan(
        name=restore_plan_name,
        description="Updated description for the restore plan",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_restore_plan(
            restore_plan=restore_plan,
            update_mask=update_mask,
        )
        print("Waiting for restore plan update operation to complete...")
        response = operation.result()
        print(f"Restore plan updated: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update restore plan {restore_plan_id} in "
            f"project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_restoreplan_update]