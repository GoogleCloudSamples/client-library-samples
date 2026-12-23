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

# [START biglake_v1beta_hivemetastoreservice_partitions_batchcreate]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta

client = biglake_hive_v1beta.HiveMetastoreServiceClient()


def batch_create_partitions(
    project_id: str, catalog_id: str, database_id: str, table_id: str
) -> None:
    """Create Hive partitions in a BigLake Hive table.

    Args:
        project_id: The Google Cloud project ID.
        catalog_id: The ID of the Hive catalog.
        database_id: The ID of the Hive database.
        table_id: The ID of the Hive table.
    """
    parent = (
        f"projects/{project_id}/catalogs/{catalog_id}/"
        f"databases/{database_id}/tables/{table_id}"
    )
    requests = [
        biglake_hive_v1beta.CreatePartitionRequest(
            parent=parent,
            partition=biglake_hive_v1beta.Partition(values=["2026-01-01"]),
        )
    ]

    try:
        request = biglake_hive_v1beta.BatchCreatePartitionsRequest(
            parent=parent,
            requests=requests,
        )
        response = client.batch_create_partitions(request=request)
        print(f"Created {len(response.partitions)} partitions.")
        for partition in response.partitions:
            print(f"Partition values: {list(partition.values)}")
            if partition.create_time:
                print(f"Creation Date: {partition.create_time}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: batch_create_partitions failed for project_id={project_id} "
            f"catalog_id={catalog_id} database_id={database_id} table_id={table_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END biglake_v1beta_hivemetastoreservice_partitions_batchcreate]