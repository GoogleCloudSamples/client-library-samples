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

# [START firestore_v1_firestore_run_query]
import sys

import google.api_core.exceptions
from google.cloud.firestore_v1.services.firestore import FirestoreClient
from google.cloud.firestore_v1.types.firestore import RunQueryRequest
from google.cloud.firestore_v1.types.query import StructuredQuery

client = FirestoreClient()


def run_query(project_id: str, database_id: str) -> None:
    """Queries documents in a Firestore database using a structured query.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        database_id: The database ID (for example, '(default)').
    """
    parent = f"projects/{project_id}/databases/{database_id}/documents"
    structured_query = StructuredQuery(
        from_=[
            StructuredQuery.CollectionSelector(
                collection_id="users",
            )
        ],
    )

    request = RunQueryRequest(
        parent=parent,
        structured_query=structured_query,
    )

    try:
        response = client.run_query(request=request)
        for result in response:
            if result.document:
                print(f"Document name: {result.document.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: run_query failed for project_id={project_id}, database_id={database_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END firestore_v1_firestore_run_query]