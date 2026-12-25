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

# [START bigquerystorage_v1_bigqueryread_read_rows]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_storage_v1

client = bigquery_storage_v1.BigQueryReadClient()


def read_rows(read_stream: str) -> None:
    """Reads rows from an active BigQuery Storage read stream.

    Args:
        read_stream: The server-generated resource name of the ReadStream to
          read rows from, in the format
          projects/{project}/locations/{location}/sessions/{session}/streams/{stream}.
    """
    try:
        stream_responses = client.read_rows(name=read_stream)
        total_rows = 0

        for response in stream_responses:
            total_rows += response.row_count
            print(f"Received batch containing {response.row_count} rows.")

        print(f"Stream read complete. Total rows processed: {total_rows}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to read rows from stream read_stream={read_stream}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigquerystorage_v1_bigqueryread_read_rows]