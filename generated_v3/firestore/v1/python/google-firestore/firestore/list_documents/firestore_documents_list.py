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

# [START firestore_v1_firestore_documents_list]
import sys

import google.api_core.exceptions
from google.cloud import firestore_v1
from google.cloud.firestore_v1.services.firestore import FirestoreClient


def list_documents(project_id: str, database_id: str, collection_id: str) -> None:
    """Lists documents in a collection within a Firestore database.

    Args:
        project_id: The Google Cloud project ID.
        database_id: The Firestore database ID, such as '(default)'.
        collection_id: The collection ID, relative to parent, to list documents from.
    """
    client = FirestoreClient()
    parent = f"projects/{project_id}/databases/{database_id}/documents"

    request = firestore_v1.types.ListDocumentsRequest(
        parent=parent,
        collection_id=collection_id,
    )

    try:
        response = client.list_documents(request=request)
        for document in response:
            print(f"Document name: {document.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListDocuments request failed for collection {collection_id} in database {database_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END firestore_v1_firestore_documents_list]