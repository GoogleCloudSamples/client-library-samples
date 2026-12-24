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

# [START sqladmin_v1beta4_sql_instances_service_list]
import sys

from google.api_core import exceptions
from google.cloud import sqladmin_v1beta4


def list(project_id: str) -> None:
    """Lists Cloud SQL instances in a project."""
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    try:
        request = sqladmin_v1beta4.SqlInstancesListRequest(
            **{"project": project_id},
        )
        response = client.list(request=request)

        for instance in response.items:
            print(f"Instance: {instance.name}")
            print(f"Database version: {instance.database_version}")
            print(f"State: {instance.state}")
    except exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list Cloud SQL instances in project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sql_instances_service_list]