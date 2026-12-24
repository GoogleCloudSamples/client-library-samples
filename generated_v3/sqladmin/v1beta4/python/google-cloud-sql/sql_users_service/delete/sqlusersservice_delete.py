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

# [START sqladmin_v1beta4_sqlusersservice_delete]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def delete(project_id: str, instance_id: str, user_id: str, host: str) -> None:
    """Deletes a database user from a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID hosting the Cloud SQL instance.
        instance_id: The Cloud SQL instance ID.
        user_id: The database user name.
        host: The host associated with the user account.
    """
    client = sqladmin_v1beta4.SqlUsersServiceClient(transport="rest")

    gcp_project_ref = project_id
    request = sqladmin_v1beta4.SqlUsersDeleteRequest(
        project=gcp_project_ref,
        instance=instance_id,
        name=user_id,
        host=host,
    )

    try:
        operation = client.delete(request=request)
        print(f"Delete operation initiated: {operation.name}")
        print(f"Operation status: {operation.status}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete user {user_id} (host={host}) from instance {instance_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlusersservice_delete]