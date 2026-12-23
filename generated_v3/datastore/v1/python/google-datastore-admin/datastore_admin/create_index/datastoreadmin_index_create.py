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

# [START datastore_v1_datastoreadmin_index_create]
import sys

import google.api_core.exceptions
from google.cloud import datastore_admin_v1


def create_index(project_id: str) -> None:
    """Creates a composite index in Cloud Datastore.

    Args:
        project_id: The Google Cloud project ID hosting the database.
    """
    client = datastore_admin_v1.DatastoreAdminClient()

    index = datastore_admin_v1.Index(
        kind="Task",
        ancestor=datastore_admin_v1.Index.AncestorMode.NONE,
        properties=[
            datastore_admin_v1.Index.IndexedProperty(
                name="priority",
                direction=datastore_admin_v1.Index.Direction.ASCENDING,
            ),
            datastore_admin_v1.Index.IndexedProperty(
                name="created",
                direction=datastore_admin_v1.Index.Direction.DESCENDING,
            ),
        ],
    )

    request = datastore_admin_v1.CreateIndexRequest(
        project_id=project_id,
        index=index,
    )

    try:
        operation = client.create_index(request=request)
        response = operation.result()
        print(f"Created index: {response.index_id}")
        print(f"Kind: {response.kind}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to create index for project_id={project_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END datastore_v1_datastoreadmin_index_create]