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

# [START firestore_v1_firestore_collectionids_list]
import sys

import google.api_core.exceptions
from google.cloud import firestore_v1
from google.cloud.firestore_v1.services.firestore import FirestoreClient

client = FirestoreClient()


def list_collection_ids(project_id: str, database_id: str) -> None:
    """Lists collection IDs in a Firestore database.

    Args:
        project_id: The Google Cloud project ID.
        database_id: The Firestore database ID, such as '(default)' for the
          default database or a custom database ID.
    """
    parent = f"projects/{project_id}/databases/{database_id}/documents"

    request = firestore_v1.types.ListCollectionIdsRequest(parent=parent)

    try:
        pager = client.list_collection_ids(request=request)
        for collection_id in pager:
            print(f"Collection ID: {collection_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the database exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListCollectionIds request failed for database"
            f" {database_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END firestore_v1_firestore_collectionids_list]