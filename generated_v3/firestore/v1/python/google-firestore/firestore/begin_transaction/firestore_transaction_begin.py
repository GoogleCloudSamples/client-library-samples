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

# [START firestore_v1_firestore_begin_transaction]
import sys

import google.api_core.exceptions
from google.cloud import firestore_v1
from google.cloud.firestore_v1.services.firestore import FirestoreClient


def begin_transaction(project_id: str, database_id: str) -> None:
    """Begins a transaction on a Firestore database.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        database_id: The Firestore database ID (for example, '(default)' or
          'example-database-id').
    """
    client = FirestoreClient()

    database = f"projects/{project_id}/databases/{database_id}"

    # Configure options for a read-write transaction.
    options = firestore_v1.types.TransactionOptions(
        read_write=firestore_v1.types.TransactionOptions.ReadWrite()
    )

    request = firestore_v1.types.BeginTransactionRequest(
        database=database,
        options=options,
    )

    try:
        response = client.begin_transaction(request=request)
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to begin transaction for project={project_id} database={database_id}: {error}",
            file=sys.stderr,
        )
        raise

    print(f"Transaction began with identifier: {response.transaction.hex()}")
# [END firestore_v1_firestore_begin_transaction]