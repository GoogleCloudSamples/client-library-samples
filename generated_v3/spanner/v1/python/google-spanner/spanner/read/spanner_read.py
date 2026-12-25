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

# [START spanner_v1_spanner_read]
import sys

import google.api_core.exceptions
from google.cloud import spanner_v1


def read(
    project_id: str, instance_id: str, database_id: str, session_id: str
) -> None:
    """Reads rows from a table in a Cloud Spanner database.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The ID of the Spanner instance.
        database_id: The ID of the Spanner database.
        session_id: The server-generated ID of the Spanner session.
    """
    client = spanner_v1.SpannerClient()

    table = "Singers"
    session = (
        f"projects/{project_id}/instances/{instance_id}/databases/{database_id}/"
        f"sessions/{session_id}"
    )
    key_set = spanner_v1.types.KeySet(all_=True)
    columns = ["SingerId", "FirstName", "LastName"]

    request = spanner_v1.ReadRequest(
        session=session,
        table=table,
        columns=columns,
        key_set=key_set,
    )

    try:
        response = client.read(request=request)
        print(f"Read data from table '{table}':")
        for row in response.rows:
            print(list(row))
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to read from table '{table}' in project '{project_id}', "
            f"instance '{instance_id}', database '{database_id}', session '{session_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END spanner_v1_spanner_read]