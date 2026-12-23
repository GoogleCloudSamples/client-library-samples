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

# [START bigquerystorage_v1_bigquerywrite_flush_rows]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_storage_v1

client = bigquery_storage_v1.BigQueryWriteClient()


def flush_rows(project_id: str, dataset_id: str, table_id: str, stream_id: str, offset: str) -> None:
    """Flush rows in a BUFFERED write stream up to the specified offset.

    Args:
        project_id: The Google Cloud project ID that owns the BigQuery dataset.
        dataset_id: The caller-chosen identifier of the BigQuery dataset.
        table_id: The caller-chosen identifier of the BigQuery table.
        stream_id: The server-generated identifier of the write stream. Must refer to a BUFFERED stream.
        offset: Ending offset of the flush operation. Rows before and including this offset are flushed.
    """
    write_stream = f"projects/{project_id}/datasets/{dataset_id}/tables/{table_id}/streams/{stream_id}"

    # Commit buffered rows to BigQuery storage up to the specified offset
    request = bigquery_storage_v1.types.FlushRowsRequest(
        write_stream=write_stream,
        offset=int(offset),
    )

    try:
        response = client.flush_rows(request=request)
        print(f"Flushed rows up to offset: {response.offset}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to flush rows for project_id={project_id} "
            f"dataset_id={dataset_id} table_id={table_id} "
            f"stream_id={stream_id} offset={offset}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigquerystorage_v1_bigquerywrite_flush_rows]