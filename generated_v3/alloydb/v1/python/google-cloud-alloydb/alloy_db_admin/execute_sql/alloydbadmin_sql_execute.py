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

# [START alloydb_v1_alloydbadmin_execute_sql]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def execute_sql(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Execute a SQL query against an AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, 'us-central1').
        cluster_id: The ID of the AlloyDB cluster containing the target instance.
        instance_id: The ID of the AlloyDB instance where SQL is executed.
    """
    instance = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/instances/{instance_id}"
    database = "postgres"
    sql_statement = "SELECT 1;"

    request = alloydb_v1.ExecuteSqlRequest(
        instance=instance,
        database=database,
        sql_statement=sql_statement,
    )

    try:
        response = client.execute_sql(request=request)
        print(f"SQL execution completed. Results: {response.sql_results}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to execute SQL for project={project_id}, "
            f"location={location_id}, cluster={cluster_id}, "
            f"instance={instance_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_execute_sql]