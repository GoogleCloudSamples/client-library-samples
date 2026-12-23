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

# [START gkebackup_v1_backupforgke_backupplan_update]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1
from google.protobuf import field_mask_pb2

client = gke_backup_v1.BackupForGKEClient()


def update_backup_plan(project_id: str, location_id: str, backup_plan_id: str) -> None:
    """Updates an existing BackupPlan resource.

    Args:
        project_id: The Google Cloud project ID where the BackupPlan is located.
        location_id: The Google Cloud region where the BackupPlan resides (for example, 'us-central1').
        backup_plan_id: The identifier of the existing BackupPlan to update.
    """
    backup_plan_name = (
        f"projects/{project_id}/locations/{location_id}/backupPlans/{backup_plan_id}"
    )

    backup_plan = gke_backup_v1.BackupPlan(
        name=backup_plan_name,
        description="Updated description for the backup plan",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_backup_plan(
            backup_plan=backup_plan,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"BackupPlan updated: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update BackupPlan (project_id={project_id}, location_id={location_id}, backup_plan_id={backup_plan_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_backupplan_update]