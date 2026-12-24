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

# [START firestore_listen]
import sys
import threading

from google.api_core import exceptions
from google.cloud import firestore_v1
from google.cloud.firestore_v1.services.firestore import FirestoreClient
import grpc


def listen(project_id: str, database_id: str) -> None:
    """Listens to changes on a Firestore database.

    Args:
        project_id: Google Cloud project ID (for example, 'example-project-id').
        database_id: Firestore database ID (for example, '(default)').
    """
    client = FirestoreClient()

    database = f"projects/{project_id}/databases/{database_id}"
    add_target = firestore_v1.types.Target(
        target_id=1,
        documents=firestore_v1.types.Target.DocumentsTarget(
            documents=[f"{database}/documents/example-collection/example-document"]
        ),
    )

    request = firestore_v1.types.ListenRequest(
        database=database,
        add_target=add_target,
    )

    stop_event = threading.Event()

    def request_generator():
        yield request
        stop_event.wait(timeout=10.0)

    try:
        metadata = [("google-cloud-resource-prefix", database)]
        stream = client._transport.listen(request_generator(), metadata=metadata)
        for response in stream:
            if response.target_change:
                print(
                    f"Target change: {response.target_change.target_change_type}"
                )
            elif response.document_change:
                print(
                    f"Document changed: {response.document_change.document.name}"
                )
            elif response.document_delete:
                print(f"Document deleted: {response.document_delete.document}")
            else:
                print(f"Listen response: {response}")
            break
    except (exceptions.GoogleAPICallError, grpc.RpcError) as error:
        print(
            f"error: Firestore listen failed for project_id={project_id}, database_id={database_id}: {error}",
            file=sys.stderr,
        )
        raise
    finally:
        stop_event.set()
# [END firestore_listen]