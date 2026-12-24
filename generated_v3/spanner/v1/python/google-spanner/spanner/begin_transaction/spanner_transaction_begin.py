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

# [START spanner_v1_spanner_begin_transaction]
import sys

import google.api_core.exceptions
from google.cloud import spanner_v1

client = spanner_v1.SpannerClient()


def begin_transaction(
    project_id: str, instance_id: str, database_id: str, session_id: str
) -> None:
    """Use the begin_transaction method

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The Cloud Spanner instance ID.
        database_id: The Cloud Spanner database ID.
        session_id: The server-generated session ID. Read it from an existing Session resource, such as the response from CreateSession.
    """
    session = f"projects/{project_id}/instances/{instance_id}/databases/{database_id}/sessions/{session_id}"
    options = spanner_v1.TransactionOptions(
        read_write=spanner_v1.TransactionOptions.ReadWrite()
    )

    request = spanner_v1.BeginTransactionRequest(
        session=session,
        options=options,
    )

    try:
        response = client.begin_transaction(request=request)
        print(f"Transaction ID: {response.id.hex()}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: begin_transaction failed for project_id={project_id} "
            f"instance_id={instance_id} database_id={database_id} "
            f"session_id={session_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END spanner_v1_spanner_begin_transaction]