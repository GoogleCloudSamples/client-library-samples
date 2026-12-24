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

# [START bigquerystorage_v1_bigqueryread_split_read_stream]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_storage_v1

client = bigquery_storage_v1.BigQueryReadClient()


def split_read_stream(
    project_id: str,
    location_id: str,
    session_id: str,
    stream_id: str,
    fraction: str,
) -> None:
    """Use the split_read_stream method

    Args:
        project_id: The Google Cloud project ID that owns the read session.
        location_id: The geographic location of the dataset and read session (for example, 'us' or 'us-central1').
        session_id: The server-generated ID of the read session.
        stream_id: The server-generated ID of the read stream to split.
        fraction: A value in the range (0.0, 1.0) specifying the fractional point at which to split the stream.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/sessions/{session_id}/"
        f"streams/{stream_id}"
    )

    request = bigquery_storage_v1.types.SplitReadStreamRequest(
        name=name,
        fraction=float(fraction),
    )

    try:
        response = client.split_read_stream(request=request)
        if response.primary_stream.name:
            print(f"Primary stream: {response.primary_stream.name}")
        if response.remainder_stream.name:
            print(f"Remainder stream: {response.remainder_stream.name}")
        else:
            print("Stream could not be split at the requested fraction.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: split_read_stream failed for project_id={project_id}, "
            f"location_id={location_id}, session_id={session_id}, "
            f"stream_id={stream_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END bigquerystorage_v1_bigqueryread_split_read_stream]