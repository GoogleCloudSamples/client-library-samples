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

# [START gkebackup_v1_backupforgke_restoreplan_create]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def create_restore_plan(
    project_id: str,
    location_id: str,
    restore_plan_id: str,
    backup_plan_id: str,
    cluster_id: str,
) -> None:
    """Create a RestorePlan in Backup for GKE.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        restore_plan_id: ID of the RestorePlan (for example, 'example-restoreplan-id').
        backup_plan_id: The ID of the source BackupPlan (for example, 'example-backup-plan-id').
        cluster_id: The ID of the target GKE cluster (for example, 'example-cluster-id').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    restore_config = gke_backup_v1.RestoreConfig(
        all_namespaces=True,
        namespaced_resource_restore_mode=gke_backup_v1.RestoreConfig.NamespacedResourceRestoreMode.FAIL_ON_CONFLICT,
        volume_data_restore_policy=gke_backup_v1.RestoreConfig.VolumeDataRestorePolicy.RESTORE_VOLUME_DATA_FROM_BACKUP,
        cluster_resource_conflict_policy=gke_backup_v1.RestoreConfig.ClusterResourceConflictPolicy.USE_EXISTING_VERSION,
    )

    restore_plan = gke_backup_v1.RestorePlan(
        backup_plan=f"projects/{project_id}/locations/{location_id}/backupPlans/{backup_plan_id}",
        cluster=f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}",
        restore_config=restore_config,
    )

    request = gke_backup_v1.CreateRestorePlanRequest(
        parent=parent,
        restore_plan=restore_plan,
        restore_plan_id=restore_plan_id,
    )

    try:
        operation = client.create_restore_plan(request=request)
        print("Waiting for restore plan creation to complete...")
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create restore plan '{restore_plan_id}' in project '{project_id}', location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_restoreplan_create]