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

# [START biglake_v1_hivemetastoreservice_partitions_batchupdate]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1
from google.protobuf import field_mask_pb2

client = biglake_hive_v1.HiveMetastoreServiceClient()


def batch_update_partitions(
    project_id: str, catalog_id: str, database_id: str, table_id: str
) -> None:
    """Update partitions in a BigLake Hive table in a batch.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        catalog_id: The ID of the Hive catalog.
        database_id: The ID of the Hive database (namespace).
        table_id: ID of the Table (for example, 'example-table-id').
    """
    requests = [
        biglake_hive_v1.UpdatePartitionRequest(
            partition=biglake_hive_v1.Partition(
                values=["2026-01-01"],
                parameters={"status": "processed"},
            ),
            update_mask=field_mask_pb2.FieldMask(paths=["parameters"]),
        )
    ]
    parent = (
        f"projects/{project_id}/catalogs/{catalog_id}/databases/{database_id}"
        f"/tables/{table_id}"
    )
    request = biglake_hive_v1.BatchUpdatePartitionsRequest(
        parent=parent,
        requests=requests,
    )

    try:
        response = client.batch_update_partitions(request=request)
        print(f"Updated partitions: {len(response.partitions)}")
        for partition in response.partitions:
            print(
                f"Partition values: {list(partition.values)}, "
                f"parameters: {dict(partition.parameters)}"
            )
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update partitions for project_id={project_id}, "
            f"catalog_id={catalog_id}, database_id={database_id}, "
            f"table_id={table_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END biglake_v1_hivemetastoreservice_partitions_batchupdate]