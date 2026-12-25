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

# [START backupdr_v1_backupdr_backupplanassociation_create]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1

client = backupdr_v1.BackupDRClient()


def create_backup_plan_association(
    project_id: str,
    location_id: str,
    backup_plan_association_id: str,
    backup_plan_id: str,
    zone: str,
    instance_id: str,
) -> None:
    """Creates a BackupPlanAssociation to protect a Compute Engine instance with a BackupPlan.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the BackupPlan is located.
        backup_plan_association_id: Caller-specified ID for the new BackupPlanAssociation.
        backup_plan_id: The ID of the existing BackupPlan to associate with the target instance.
        zone: The Compute Engine zone where the target instance is located.
        instance_id: The ID of the Compute Engine instance to protect.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    backup_plan_association = backupdr_v1.BackupPlanAssociation(
        backup_plan=f"{parent}/backupPlans/{backup_plan_id}",
        resource_type="compute.googleapis.com/Instance",
        resource=f"projects/{project_id}/zones/{zone}/instances/{instance_id}",
    )

    try:
        operation = client.create_backup_plan_association(
            parent=parent,
            backup_plan_association_id=backup_plan_association_id,
            backup_plan_association=backup_plan_association,
        )
        response = operation.result()
        print(f"Created backup plan association: {response.name}")
        print(f"Backup plan: {response.backup_plan}")
        print(f"Creation date: {response.create_time}")
        print(f"Resource: {response.resource}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create backup plan association "
            f"(project_id={project_id}, location_id={location_id}, "
            f"backup_plan_association_id={backup_plan_association_id}, "
            f"backup_plan_id={backup_plan_id}, zone={zone}, "
            f"instance_id={instance_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1_backupdr_backupplanassociation_create]