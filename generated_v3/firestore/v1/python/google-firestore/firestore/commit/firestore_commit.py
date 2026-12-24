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

# [START firestore_v1_firestore_commit]
import sys

import google.api_core.exceptions
from google.cloud import firestore_v1
from google.cloud.firestore_v1.services.firestore import FirestoreClient


def commit(project_id: str, database_id: str) -> None:
    """Commits document mutations atomically to Firestore.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        database_id: The Firestore database ID (for example, '(default)').
    """
    client = FirestoreClient()

    database = f"projects/{project_id}/databases/{database_id}"
    document_path = f"{database}/documents/example-collection/example-document"

    writes = [
        firestore_v1.types.Write(
            update=firestore_v1.types.Document(
                name=document_path,
                fields={
                    "title": firestore_v1.types.Value(
                        string_value="Example Title"
                    ),
                },
            )
        )
    ]

    request = firestore_v1.types.CommitRequest(
        database=database,
        writes=writes,
    )

    try:
        response = client.commit(request=request)
        print(f"Commit applied at: {response.commit_time}")
        print(f"Number of write results: {len(response.write_results)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: commit failed for project_id={project_id} database_id={database_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END firestore_v1_firestore_commit]