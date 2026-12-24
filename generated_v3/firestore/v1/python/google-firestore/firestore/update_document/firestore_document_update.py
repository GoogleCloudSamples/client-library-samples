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

# [START firestore_v1_firestore_document_update]
import sys

import google.api_core.exceptions
from google.cloud import firestore_v1
from google.cloud.firestore_v1.services.firestore import FirestoreClient

client = FirestoreClient()


def update_document(project_id: str, database_id: str, document_path: str) -> None:
    """Updates a document using the update_document method.

    Args:
        project_id: The Google Cloud project ID.
        database_id: The Firestore database ID, typically '(default)'.
        document_path: The relative path of the document within the database
            (for example, 'cities/SF').
    """
    formatted_name = (
        f"projects/{project_id}/databases/{database_id}/documents/{document_path}"
    )
    document = firestore_v1.types.Document(
        name=formatted_name,
        fields={
            "description": firestore_v1.types.Value(
                string_value="Updated description"
            )
        },
    )
    update_mask = firestore_v1.types.DocumentMask(field_paths=["description"])

    try:
        response = client.update_document(
            document=document,
            update_mask=update_mask,
        )
        print(f"Document updated: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update document {document_path} in database {database_id} (project {project_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END firestore_v1_firestore_document_update]