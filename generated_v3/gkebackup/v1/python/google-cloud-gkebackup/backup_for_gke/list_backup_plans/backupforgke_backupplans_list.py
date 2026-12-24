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

# [START gkebackup_v1_backupforgke_backupplans_list]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def list_backup_plans(project_id: str, location_id: str) -> None:
    """List Backup for GKE backup plans in a given project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = gke_backup_v1.ListBackupPlansRequest(parent=parent)

    try:
        page_result = client.list_backup_plans(request=request)
        for backup_plan in page_result:
            print(f"Name: {backup_plan.name}")
            print(f"Cluster: {backup_plan.cluster}")
            print(f"Description: {backup_plan.description}")
            print(f"State: {backup_plan.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list backup plans for project_id={project_id}, location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_backupplans_list]