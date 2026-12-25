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

# [START sqladmin_v1beta4_sqlusersservice_list]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def list(project_id: str, instance_id: str) -> None:
    """Lists database users for a Cloud SQL instance.

    Args:
        project_id: Google Cloud project ID hosting the Cloud SQL instance.
        instance_id: Cloud SQL instance ID to list users from.
    """
    client = sqladmin_v1beta4.SqlUsersServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlUsersListRequest(
        project=str(project_id),
        instance=instance_id,
    )

    try:
        response = client.list(request=request)
        for user in response.items:
            print(f"User: {user.name} (Host: {user.host})")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list users for project_id={project_id} instance_id={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlusersservice_list]