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

# [START sqladmin_v1beta4_sqlinstancesservice_truncate_log]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def truncate_log(project: str, instance_id: str) -> None:
    """Truncates a Cloud SQL instance log table.

    Args:
        project: The Google Cloud project ID.
        instance_id: The Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    body = sqladmin_v1beta4.InstancesTruncateLogRequest(
        truncate_log_context=sqladmin_v1beta4.TruncateLogContext(
            log_type="MYSQL_GENERAL_TABLE"
        )
    )

    request = sqladmin_v1beta4.SqlInstancesTruncateLogRequest(
        project=project,
        instance=instance_id,
        body=body,
    )

    try:
        response = client.truncate_log(request=request)
        print(f"Operation name: {response.name}")
        print(f"Operation status: {response.status}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to truncate log for project={project} instance_id={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_truncate_log]