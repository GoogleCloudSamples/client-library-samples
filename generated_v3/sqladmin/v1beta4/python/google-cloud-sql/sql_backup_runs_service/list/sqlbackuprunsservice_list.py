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

# [START sqladmin_v1beta4_sqlbackuprunsservice_list]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def list(project_id: str, instance_id: str) -> None:
    """Lists backup runs for a Cloud SQL instance."""
    client = sqladmin_v1beta4.SqlBackupRunsServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlBackupRunsListRequest(
        **{"project": project_id, "instance": instance_id}
    )

    try:
        response = client.list(request=request)
        for backup_run in response:
            print(
                f"Backup run ID: {backup_run.id}, "
                f"Description: {backup_run.description}, "
                f"Enqueued time: {backup_run.enqueued_time}, "
                f"Instance: {backup_run.instance}, "
                f"Status: {backup_run.status.name}"
            )
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list backup runs for project={project_id!r} instance={instance_id!r}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlbackuprunsservice_list]