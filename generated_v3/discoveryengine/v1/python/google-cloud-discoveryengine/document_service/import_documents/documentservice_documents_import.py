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

# [START discoveryengine_v1_documentservice_import_documents]
import sys

import google.api_core.exceptions
from google.api_core.client_options import ClientOptions
from google.cloud import discoveryengine_v1


def import_documents(
    project_id: str, location_id: str, data_store_id: str, branch_id: str
) -> None:
    """Imports documents into a specified branch using inline source.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'global')
        data_store_id: ID of the DataStore (for example, 'example-datastore-id')
        branch_id: ID of the Branch (for example, 'default_branch')
    """
    client_options = (
        ClientOptions(api_endpoint=f"{location_id}-discoveryengine.googleapis.com")
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1.DocumentServiceClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/dataStores/{data_store_id}/branches/{branch_id}"
    )
    inline_source = discoveryengine_v1.ImportDocumentsRequest.InlineSource(
        documents=[
            discoveryengine_v1.Document(
                id="example-document-1",
                struct_data={
                    "title": "Example Document Title",
                    "content": "Example document content for structured data.",
                },
            ),
        ]
    )
    request = discoveryengine_v1.ImportDocumentsRequest(
        parent=parent,
        inline_source=inline_source,
    )

    try:
        operation = client.import_documents(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        response = operation.result()
        print(f"Import completed successfully: {response}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to import documents for project_id={project_id}, "
            f"location_id={location_id}, data_store_id={data_store_id}, "
            f"branch_id={branch_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_documentservice_import_documents]