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

# [START spanner_v1_spanner_rollback]
import base64
import sys

import google.api_core.exceptions
from google.cloud import spanner_v1

client = spanner_v1.SpannerClient()


def rollback(transaction_id: str, project_id: str, instance_id: str, database_id: str, session_id: str) -> None:
    """Rolls back an active Cloud Spanner transaction.

    Args:
        transaction_id: Base64-encoded transaction ID from BeginTransaction.
        project_id: Google Cloud project ID.
        instance_id: Cloud Spanner instance ID.
        database_id: Cloud Spanner database ID.
        session_id: Cloud Spanner session ID.
    """
    session = f"projects/{project_id}/instances/{instance_id}/databases/{database_id}/sessions/{session_id}"
    transaction_id_bytes = (
        base64.b64decode(transaction_id) if isinstance(transaction_id, str) else transaction_id
    )

    request = spanner_v1.RollbackRequest(
        session=session,
        transaction_id=transaction_id_bytes,
    )

    try:
        client.rollback(request=request)
        print(f"Rolled back transaction in session: {session}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to roll back transaction in project={project_id}, "
            f"instance={instance_id}, database={database_id}, session={session_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END spanner_v1_spanner_rollback]