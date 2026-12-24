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

# [START alloydb_v1beta_alloydbadmin_execute_sql]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def execute_sql(
    project_id: str,
    location_id: str,
    cluster_id: str,
    instance_id: str,
    password: str,
) -> None:
    """Executes a SQL query on a specified AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB instance is
          located.
        cluster_id: The ID of the AlloyDB cluster containing the instance.
        instance_id: The ID of the AlloyDB instance where the SQL statement
          executes.
        password: The database native user's password.
    """
    sql_statement = "SELECT 1;"
    user = "postgres"
    database = "postgres"
    instance = (
        f"projects/{project_id}/locations/{location_id}"
        f"/clusters/{cluster_id}/instances/{instance_id}"
    )

    request = alloydb_v1beta.ExecuteSqlRequest(
        instance=instance,
        database=database,
        user=user,
        password=password,
        sql_statement=sql_statement,
    )

    try:
        response = client.execute_sql(request=request)
        print("SQL query executed successfully.")
        for sql_result in response.sql_results:
            column_names = [col.name for col in sql_result.columns]
            print(f"Columns: {column_names}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to execute SQL on {instance}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_execute_sql]