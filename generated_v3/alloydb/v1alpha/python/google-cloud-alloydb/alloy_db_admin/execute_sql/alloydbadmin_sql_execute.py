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

# [START alloydb_v1alpha_alloydbadmin_execute_sql]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def execute_sql(
    project_id: str,
    location_id: str,
    cluster_id: str,
    instance_id: str,
    password: str,
) -> None:
    """Use the execute_sql method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region hosting the AlloyDB cluster and instance.
        cluster_id: The AlloyDB cluster ID.
        instance_id: The AlloyDB instance ID.
        password: The database native user's password.
    """
    instance = (
        f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/instances/{instance_id}"
    )
    user = "postgres"
    database = "postgres"
    sql_statement = "SELECT 1;"

    request = alloydb_v1alpha.ExecuteSqlRequest(
        instance=instance,
        database=database,
        user=user,
        sql_statement=sql_statement,
        password=password,
    )

    try:
        response = client.execute_sql(request=request)
        print(f"SQL execution response: {response}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: execute_sql failed for project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id} "
            f"instance_id={instance_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_execute_sql]