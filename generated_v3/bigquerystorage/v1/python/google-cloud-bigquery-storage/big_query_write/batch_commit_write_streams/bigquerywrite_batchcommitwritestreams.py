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

# [START bigquerystorage_v1_bigquerywrite_batch_commit_write_streams]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_storage_v1

client = bigquery_storage_v1.BigQueryWriteClient()


def batch_commit_write_streams(project_id: str, dataset_id: str, table_id: str, write_stream_id: str) -> None:
    """Batch-commits finalized PENDING write streams for a BigQuery table.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        dataset_id: Caller-chosen ID of the BigQuery dataset (for example, 'example_dataset').
        table_id: Caller-chosen ID of the BigQuery table (for example, 'example_table').
        write_stream_id: Server-generated ID of the write stream to commit (for example, 'example-stream-id').
    """
    parent = f"projects/{project_id}/datasets/{dataset_id}/tables/{table_id}"
    write_streams = [
        f"projects/{project_id}/datasets/{dataset_id}/tables/{table_id}/streams/{write_stream_id}"
    ]
    request = bigquery_storage_v1.types.BatchCommitWriteStreamsRequest(
        parent=parent,
        write_streams=write_streams,
    )

    try:
        response = client.batch_commit_write_streams(request=request)
        print(f"Committed write streams at: {response.commit_time}")
        for error in response.stream_errors:
            print(f"Stream error encountered: {error.error_message}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to batch commit write streams for project={project_id} "
            f"dataset={dataset_id} table={table_id} write_stream={write_stream_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END bigquerystorage_v1_bigquerywrite_batch_commit_write_streams]