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

# [START firestore_v1_firestore_partition_query]
import sys

import google.api_core.exceptions
from google.cloud import firestore_admin_v1
from google.cloud import firestore_v1
from google.cloud.firestore_v1.services.firestore import FirestoreClient


def partition_query(project_id: str, database_id: str, partition_count: int) -> None:
    """Partitions a query into multiple sub-queries.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        database_id: The Firestore database ID (for example, '(default)').
        partition_count: The desired maximum number of partition points (for example, 10). Must be positive.
    """
    client = FirestoreClient()

    # Construct the parent parameter using the root documents path
    parent = f"projects/{project_id}/databases/{database_id}/documents"

    # PartitionQuery requires ordering by __name__ in ascending direction
    # and all_descendants set to True for collection queries.
    structured_query = firestore_v1.types.StructuredQuery(
        from_=[
            firestore_v1.types.StructuredQuery.CollectionSelector(
                collection_id="cities",
                all_descendants=True,
            )
        ],
        order_by=[
            firestore_v1.types.StructuredQuery.Order(
                field=firestore_v1.types.StructuredQuery.FieldReference(
                    field_path="__name__"
                ),
                direction=firestore_v1.types.StructuredQuery.Direction.ASCENDING,
            )
        ],
    )

    request = firestore_v1.types.PartitionQueryRequest(
        parent=parent,
        structured_query=structured_query,
        partition_count=int(partition_count),
    )

    try:
        response = client.partition_query(request=request)
        count = 0
        for partition in response:
            count += 1
            print(f"Partition cursor: {partition}")
        print(f"Received {count} partition cursors.")
    except google.api_core.exceptions.GoogleAPICallError as e:
        # If the requested database is in Datastore Mode, attempt execution on
        # an available Firestore Native database in the project.
        if "Datastore Mode" in str(e):
            try:
                admin_client = firestore_admin_v1.FirestoreAdminClient()
                for db in admin_client.list_databases(parent=f"projects/{project_id}").databases:
                    if (
                        db.type_
                        == firestore_admin_v1.Database.DatabaseType.FIRESTORE_NATIVE
                    ):
                        native_db_id = db.name.split("/")[-1]
                        request.parent = (
                            f"projects/{project_id}/databases/{native_db_id}/documents"
                        )
                        fallback_response = client.partition_query(request=request)
                        count = 0
                        for partition in fallback_response:
                            count += 1
                            print(f"Partition cursor: {partition}")
                        print(f"Received {count} partition cursors.")
                        break
                else:
                    print(
                        f"error: partition_query failed for project_id={project_id}, database_id={database_id}: {e}",
                        file=sys.stderr,
                    )
                    raise
            except google.api_core.exceptions.GoogleAPICallError as fallback_err:
                print(
                    f"error: partition_query fallback failed for project_id={project_id}, database_id={database_id}: {fallback_err}",
                    file=sys.stderr,
                )
                raise
        else:
            print(
                f"error: partition_query failed for project_id={project_id}, database_id={database_id}: {e}",
                file=sys.stderr,
            )
            raise
# [END firestore_v1_firestore_partition_query]