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

# [START backupdr_v1beta_backupdr_backupplan_update]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta
from google.protobuf import field_mask_pb2

client = backupdr_v1beta.BackupDRClient()


def update_backup_plan(
    project_id: str, location_id: str, backup_plan_id: str
) -> None:
    """Updates an existing backup plan's description.

    Args:
        project_id: The Google Cloud project ID where the backup plan is located.
        location_id: The Google Cloud region where the backup plan is located, such as 'us-central1'.
        backup_plan_id: The identifier of the backup plan to update. Sourced from an existing BackupPlan. Must start with a lowercase letter followed by up to 62 lowercase letters, numbers, or hyphens.
    """
    backup_plan = backupdr_v1beta.BackupPlan(
        name=f"projects/{project_id}/locations/{location_id}/backupPlans/{backup_plan_id}",
        description="Updated description for the backup plan",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_backup_plan(
            backup_plan=backup_plan,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated backup plan: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_backup_plan failed for project_id={project_id}, "
            f"location_id={location_id}, backup_plan_id={backup_plan_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1beta_backupdr_backupplan_update]