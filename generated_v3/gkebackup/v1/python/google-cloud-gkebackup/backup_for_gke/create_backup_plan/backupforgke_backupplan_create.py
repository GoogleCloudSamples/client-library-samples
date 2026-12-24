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

# [START gkebackup_v1_backupforgke_backupplan_create]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1


def create_backup_plan(
    project_id: str, location_id: str, backup_plan_id: str, cluster_id: str
) -> None:
    """Creates a BackupPlan resource for an existing GKE cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        backup_plan_id: The client-assigned ID for the new BackupPlan (for example, 'example-backup-plan').
        cluster_id: The ID of the target GKE cluster to back up (for example, 'example-cluster').
    """
    client = gke_backup_v1.BackupForGKEClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    backup_plan = gke_backup_v1.BackupPlan(
        cluster=f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}",
        backup_config=gke_backup_v1.BackupPlan.BackupConfig(
            all_namespaces=True,
        ),
    )

    try:
        operation = client.create_backup_plan(
            parent=parent,
            backup_plan=backup_plan,
            backup_plan_id=backup_plan_id,
        )
        response = operation.result()
        print(f"Created backup plan: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create backup plan {backup_plan_id} in {parent} for cluster {cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_backupplan_create]