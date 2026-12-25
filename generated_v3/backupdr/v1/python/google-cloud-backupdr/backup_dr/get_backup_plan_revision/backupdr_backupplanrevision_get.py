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

# [START backupdr_v1_backupdr_backupplanrevision_get]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1

client = backupdr_v1.BackupDRClient()


def get_backup_plan_revision(
    project_id: str, location_id: str, backup_plan_id: str, revision_id: str
) -> None:
    """Retrieve a BackupPlanRevision by project, location, plan, and revision ID.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        backup_plan_id: ID of the BackupPlan (for example, 'example-backupplan-id').
        revision_id: Server-generated identifier of the BackupPlan revision (for example, 'v0' or 'v1').
    """
    name = f"projects/{project_id}/locations/{location_id}/backupPlans/{backup_plan_id}/revisions/{revision_id}"

    request = backupdr_v1.GetBackupPlanRevisionRequest(
        name=name,
    )

    try:
        response = client.get_backup_plan_revision(request=request)
        print(f"Retrieved backup plan revision: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Revision ID: {response.revision_id}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get backup plan revision "
            f"(project_id={project_id}, location_id={location_id}, "
            f"backup_plan_id={backup_plan_id}, revision_id={revision_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1_backupdr_backupplanrevision_get]