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

# [START backupdr_v1_backupdr_backupplanassociation_delete]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1

client = backupdr_v1.BackupDRClient()


def delete_backup_plan_association(
    project_id: str, location_id: str, backup_plan_association_id: str
) -> None:
    """Delete a BackupPlanAssociation resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the backup plan association is located (for example, 'us-central1').
        backup_plan_association_id: The ID of the BackupPlanAssociation to delete (for example, 'example-backup-plan-association').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupPlanAssociations/{backup_plan_association_id}"
    )

    try:
        # DeleteBackupPlanAssociation is a long-running operation; wait for completion
        operation = client.delete_backup_plan_association(name=name)
        operation.result()

        print(f"Deleted backup plan association: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete backup plan association {backup_plan_association_id} "
            f"in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1_backupdr_backupplanassociation_delete]