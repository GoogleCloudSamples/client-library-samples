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

# [START biglake_v1_hivemetastoreservice_partitions_batchdelete]
import sys

from google.api_core import exceptions
from google.cloud import biglake_hive_v1


def batch_delete_partitions(
    project_id: str, catalog_id: str, database_id: str, table_id: str
) -> None:
    """Deletes multiple partitions from a Hive table.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        catalog_id: The caller-chosen ID of the Hive catalog (for example,
            'example-catalog-id').
        database_id: The caller-chosen ID of the Hive database (for example,
            'example-database-id').
        table_id: The caller-chosen ID of the Hive table (for example,
            'example-table-id').
    """
    client = biglake_hive_v1.HiveMetastoreServiceClient()

    parent = (
        f"projects/{project_id}/catalogs/{catalog_id}"
        f"/databases/{database_id}/tables/{table_id}"
    )
    partition_values = [biglake_hive_v1.PartitionValues(values=["2026", "01"])]

    request = biglake_hive_v1.BatchDeletePartitionsRequest(
        parent=parent,
        partition_values=partition_values,
    )

    try:
        client.batch_delete_partitions(request=request)
        print(f"Deleted partitions from table: {parent}")
    except exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to batch delete partitions for project_id={project_id}, "
            f"catalog_id={catalog_id}, database_id={database_id}, table_id={table_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1_hivemetastoreservice_partitions_batchdelete]