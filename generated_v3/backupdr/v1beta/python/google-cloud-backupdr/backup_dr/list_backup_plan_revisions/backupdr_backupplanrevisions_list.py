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

# [START backupdr_v1beta_backupdr_backupplanrevisions_list]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta

client = backupdr_v1beta.BackupDRClient()


def list_backup_plan_revisions(
    project_id: str, location_id: str, backup_plan_id: str
) -> None:
    """Lists revisions for a BackupPlan in a project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the BackupPlan is located (for example, 'us-central1').
        backup_plan_id: The caller-chosen identifier of the BackupPlan (for example, 'example-backupplan-id'). Must start with a lowercase letter followed by up to 62 lowercase letters, numbers, or hyphens.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupPlans/{backup_plan_id}"
    )

    request = backupdr_v1beta.ListBackupPlanRevisionsRequest(parent=parent)

    try:
        page_result = client.list_backup_plan_revisions(request=request)
        for revision in page_result:
            print(f"Revision Name: {revision.name}")
            print(f"Create Time: {revision.create_time}")
            print(f"Revision ID: {revision.revision_id}")
            print(f"State: {revision.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list backup plan revisions for project_id={project_id}, "
            f"location_id={location_id}, backup_plan_id={backup_plan_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1beta_backupdr_backupplanrevisions_list]