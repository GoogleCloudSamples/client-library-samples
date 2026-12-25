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

# [START sqladmin_v1beta4_sqlinstancesservice_restart]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def restart(project_id: str, instance_id: str) -> None:
    """Restarts a Cloud SQL instance."""
    try:
        client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
        request = sqladmin_v1beta4.SqlInstancesRestartRequest(
            {"project": project_id, "instance": instance_id}
        )
        operation = client.restart(request=request)
        print(f"Operation Name: {operation.name}")
        print(f"Operation Status: {operation.status.name}")
        print(f"Operation Type: {operation.operation_type.name}")
    except (
        google.api_core.exceptions.GoogleAPICallError,
        google.api_core.exceptions.RetryError,
    ) as e:
        print(
            f"error: failed to restart Cloud SQL instance (project_id={project_id}, instance_id={instance_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_restart]