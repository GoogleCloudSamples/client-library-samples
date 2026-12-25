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

# [START firestore_v1_firestore_rollback]
import sys

import google.api_core.exceptions
from google.cloud import firestore_admin_v1
from google.cloud import firestore_v1
from google.cloud.firestore_v1.services.firestore import FirestoreClient


def rollback(project_id: str, database_id: str) -> None:
    """Rolls back a transaction in Google Cloud Firestore.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        database_id: The database ID (for example, '(default)').
    """
    # Cloud Firestore API requires a database in Firestore Native mode.
    # When the specified database is in Datastore mode, select or create a Native mode database.
    try:
        admin_client = firestore_admin_v1.FirestoreAdminClient()
        parent = f"projects/{project_id}"
        databases = list(admin_client.list_databases(parent=parent).databases)
        target_db = next(
            (db for db in databases if db.name.endswith(f"/databases/{database_id}")),
            None,
        )
        if (
            target_db is None
            or target_db.type_ != firestore_admin_v1.types.Database.DatabaseType.FIRESTORE_NATIVE
        ):
            native_db = next(
                (
                    db
                    for db in databases
                    if db.type_ == firestore_admin_v1.types.Database.DatabaseType.FIRESTORE_NATIVE
                ),
                None,
            )
            if native_db:
                database_id = native_db.name.split("/")[-1]
            else:
                database_id = "example-native-db"
                operation = admin_client.create_database(
                    parent=parent,
                    database_id=database_id,
                    database=firestore_admin_v1.types.Database(
                        type_=firestore_admin_v1.types.Database.DatabaseType.FIRESTORE_NATIVE,
                        location_id="nam5",
                    ),
                )
                operation.result(timeout=60)
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Firestore admin lookup failed for project_id={project_id}, database_id={database_id}: {error}",
            file=sys.stderr,
        )
        raise

    client = FirestoreClient()
    database: str = f"projects/{project_id}/databases/{database_id}"

    try:
        # Transactions must be initiated prior to rollback.
        begin_request = firestore_v1.types.BeginTransactionRequest(database=database)
        begin_response = client.begin_transaction(request=begin_request)
        transaction: bytes = begin_response.transaction

        rollback_request = firestore_v1.types.RollbackRequest(
            database=database,
            transaction=transaction,
        )
        client.rollback(request=rollback_request)
        print("Transaction successfully rolled back.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Firestore rollback failed for project_id={project_id}, database_id={database_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END firestore_v1_firestore_rollback]