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

# [START sqladmin_v1_sqlbackuprunsservice_insert]
import sys

from googleapiclient import discovery
from googleapiclient.errors import HttpError


def insert(project_id: str, instance_id: str) -> None:
    """Creates an on-demand backup run for a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID hosting the Cloud SQL instance.
        instance_id: The Cloud SQL instance identifier.
    """
    service = discovery.build("sqladmin", "v1")

    backup_run = {
        "description": "Manual on-demand backup",
    }

    proj_id = project_id
    request = service.backupRuns().insert(
        project=proj_id,
        instance=instance_id,
        body=backup_run,
    )

    try:
        operation = request.execute()
        print(f"Backup operation started: {operation.get('name')}")
        print(f"Operation status: {operation.get('status')}")
    except HttpError as err:
        print(
            f"error: failed to insert backup run for project={project_id} instance={instance_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1_sqlbackuprunsservice_insert]
