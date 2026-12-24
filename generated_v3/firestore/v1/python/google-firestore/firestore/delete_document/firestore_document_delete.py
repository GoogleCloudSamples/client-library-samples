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

# [START firestore_v1_firestore_document_delete]
import sys

import google.api_core.exceptions
from google.cloud.firestore_v1.services.firestore import FirestoreClient


def delete_document(project_id: str, database_id: str, document_path_id: str) -> None:
    """Deletes a document from a Firestore database.

    Args:
        project_id: The Google Cloud project ID.
        database_id: The ID of the Firestore database.
        document_path_id: The relative path of the document to delete.
    """
    client = FirestoreClient()
    name = f"projects/{project_id}/databases/{database_id}/documents/{document_path_id}"

    try:
        client.delete_document(name=name)
        print(f"Deleted document: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteDocument request failed for document {document_path_id} in database {database_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END firestore_v1_firestore_document_delete]