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

# [START sqladmin_v1beta4_sqlinstancesservice_execute_sql]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def execute_sql(instance_id: str, project_id: str) -> None:
    """Executes a SQL statement on a Cloud SQL instance.

    Args:
        instance_id: The Cloud SQL instance ID.
        project_id: The Google Cloud project ID containing the Cloud SQL instance.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    body = sqladmin_v1beta4.ExecuteSqlPayload(
        sql_statement="SELECT 1;",
        database="postgres",
        auto_iam_authn=True,
    )

    request = sqladmin_v1beta4.SqlInstancesExecuteSqlRequest(
        instance=instance_id,
        body=body,
    )
    setattr(request, "project", project_id)

    try:
        response = client.execute_sql(request=request)
        print(f"Instance ID: {instance_id}")
        print(f"Results: {response.results}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to execute SQL on project_id={project_id} instance_id={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_execute_sql]