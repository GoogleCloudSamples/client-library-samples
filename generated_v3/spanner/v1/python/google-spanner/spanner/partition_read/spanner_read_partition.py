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

# [START spanner_v1_spanner_partition_read]
import sys

import google.api_core.exceptions
from google.cloud import spanner_v1


def partition_read(
    project_id: str, instance_id: str, database_id: str, session_id: str
) -> None:
    """Reads partitions for parallel execution from a table.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The Cloud Spanner instance ID.
        database_id: The Cloud Spanner database ID.
        session_id: The server-generated Spanner session ID.
    """
    client = spanner_v1.SpannerClient()

    table = "Singers"
    key_set = spanner_v1.types.KeySet(all_=True)
    session = f"projects/{project_id}/instances/{instance_id}/databases/{database_id}/sessions/{session_id}"
    transaction = spanner_v1.TransactionSelector(
        begin=spanner_v1.TransactionOptions(
            read_only=spanner_v1.TransactionOptions.ReadOnly(strong=True)
        )
    )

    request = spanner_v1.PartitionReadRequest(
        session=session,
        transaction=transaction,
        table=table,
        key_set=key_set,
        columns=["SingerId", "FirstName", "LastName"],
    )

    try:
        response = client.partition_read(request=request)
        print(f"Partitions received: {len(response.partitions)}")
        for partition in response.partitions:
            print(f"Partition token: {partition.partition_token}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: PartitionRead failed for project={project_id}, "
            f"instance={instance_id}, database={database_id}, session={session_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END spanner_v1_spanner_partition_read]