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

# [START firestore_v1_firestore_batch_write]
import sys

import google.api_core.exceptions
from google.cloud import firestore_v1
from google.cloud.firestore_v1.services.firestore import FirestoreClient


def batch_write(project_id: str, database_id: str) -> None:
    """Execute batch write operations on a Firestore database.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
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
                    "status": firestore_v1.types.Value(string_value="active"),
                },
            )
        )
    ]
    request = firestore_v1.types.BatchWriteRequest(
        database=database,
        writes=writes,
    )

    try:
        response = client.batch_write(request=request)
        for write_result in response.write_results:
            print(f"Applied write at: {write_result.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: batch_write failed for project_id={project_id}, database_id={database_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END firestore_v1_firestore_batch_write]