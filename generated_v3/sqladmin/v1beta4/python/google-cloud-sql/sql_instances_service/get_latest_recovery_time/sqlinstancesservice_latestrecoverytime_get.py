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

# [START sql_instances_get_latest_recovery_time]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def get_latest_recovery_time(project_id: str, instance_id: str) -> None:
    """Retrieves the latest recovery time for a Cloud SQL instance."""
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlInstancesGetLatestRecoveryTimeRequest(
        project=str(project_id),
        instance=instance_id,
    )

    try:
        response = client.get_latest_recovery_time(request=request)
        print(f"Earliest recovery time: {response.earliest_recovery_time}")
        print(f"Kind: {response.kind}")
        print(f"Latest recovery time: {response.latest_recovery_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve latest recovery time for instance {instance_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sql_instances_get_latest_recovery_time]