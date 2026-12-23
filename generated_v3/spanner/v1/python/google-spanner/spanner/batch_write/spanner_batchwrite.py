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

# [START spanner_v1_spanner_batch_write]
import sys

import google.api_core.exceptions
from google.cloud import spanner_v1
from google.protobuf import struct_pb2

client = spanner_v1.SpannerClient()


def batch_write(
    project_id: str, instance_id: str, database_id: str, session_id: str
) -> None:
    """Performs a batch write on Cloud Spanner using idempotent mutations.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The caller-chosen ID of the Spanner instance.
        database_id: The caller-chosen ID of the Spanner database.
        session_id: The server-generated ID of the Spanner session.
    """
    row = struct_pb2.ListValue(
        values=[
            struct_pb2.Value(string_value="1"),
            struct_pb2.Value(string_value="Marc"),
            struct_pb2.Value(string_value="Richards"),
        ]
    )
    mutation = spanner_v1.Mutation(
        insert_or_update=spanner_v1.Mutation.Write(
            table="Singers",
            columns=["SingerId", "FirstName", "LastName"],
            values=[row],
        )
    )
    mutation_groups = [
        spanner_v1.BatchWriteRequest.MutationGroup(mutations=[mutation])
    ]
    session = (
        f"projects/{project_id}/instances/{instance_id}"
        f"/databases/{database_id}/sessions/{session_id}"
    )

    try:
        response_stream = client.batch_write(
            session=session,
            mutation_groups=mutation_groups,
        )
        for response in response_stream:
            print(f"Commit timestamp: {response.commit_timestamp}")
            print(f"Mutation group indexes: {list(response.indexes)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: batch write failed for project_id={project_id}, "
            f"instance_id={instance_id}, database_id={database_id}, "
            f"session_id={session_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END spanner_v1_spanner_batch_write]