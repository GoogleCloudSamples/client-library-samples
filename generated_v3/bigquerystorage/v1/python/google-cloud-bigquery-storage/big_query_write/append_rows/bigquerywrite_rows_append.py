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

# [START bigquerystorage_v1_bigquerywrite_append_rows]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_storage_v1
from google.protobuf import descriptor_pb2

client = bigquery_storage_v1.BigQueryWriteClient()


def append_rows(project_id: str, dataset_id: str, table_id: str, stream_id: str) -> None:
    """Append protocol buffer rows to a BigQuery write stream.

    Args:
        project_id: The Google Cloud project ID.
        dataset_id: The ID of the BigQuery dataset.
        table_id: The ID of the BigQuery table to append rows to.
        stream_id: The write stream ID, or '_default' for the table's default stream.
    """
    write_stream = (
        f"projects/{project_id}/datasets/{dataset_id}/tables/{table_id}/streams/{stream_id}"
    )

    proto_schema = bigquery_storage_v1.types.ProtoSchema()
    proto_descriptor = descriptor_pb2.DescriptorProto()
    proto_descriptor.name = "SampleRow"
    field_descriptor = proto_descriptor.field.add()
    field_descriptor.name = "example_column"
    field_descriptor.number = 1
    field_descriptor.type = descriptor_pb2.FieldDescriptorProto.TYPE_STRING
    proto_schema.proto_descriptor = proto_descriptor

    proto_rows = bigquery_storage_v1.types.AppendRowsRequest.ProtoData(
        writer_schema=proto_schema,
        rows=bigquery_storage_v1.types.ProtoRows(
            serialized_rows=[b"\n\x0cHello World!"]
        ),
    )

    request = bigquery_storage_v1.types.AppendRowsRequest(
        write_stream=write_stream,
        proto_rows=proto_rows,
    )

    try:
        responses = client.append_rows(iter([request]))
        for response in responses:
            print(f"Appended rows to stream: {write_stream}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the destination table or stream exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: AppendRows request failed for stream {stream_id} on table {table_id} in dataset {dataset_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END bigquerystorage_v1_bigquerywrite_append_rows]