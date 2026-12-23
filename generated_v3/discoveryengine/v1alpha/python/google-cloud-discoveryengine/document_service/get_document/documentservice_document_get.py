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

# [START discoveryengine_v1alpha_documentservice_document_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.DocumentServiceClient()


def get_document(project_id: str, location_id: str, data_store_id: str, branch_id: str, document_id: str) -> None:
    """Retrieve a Discovery Engine document.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud location where the data store resides (for example, 'global')
        data_store_id: The ID of the DataStore (for example, 'example-datastore-id').
        branch_id: The ID of the branch (for example, 'default_branch' or '0').
        document_id: The ID of the Document to retrieve (for example, 'example-document-id'). Must conform to RFC-1034 with a maximum of 63 characters.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/dataStores/"
        f"{data_store_id}/branches/{branch_id}/documents/{document_id}"
    )

    request = discoveryengine_v1alpha.GetDocumentRequest(name=name)

    try:
        response = client.get_document(request=request)
        print(f"Retrieved document: {response.name}")
        print(f"Document ID: {response.id}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get document {document_id} in project {project_id}, "
            f"location {location_id}, data store {data_store_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_documentservice_document_get]