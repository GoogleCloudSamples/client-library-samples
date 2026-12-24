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

# [START discoveryengine_v1_documentservice_document_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.DocumentServiceClient()


def get_document(
    project_id: str,
    location_id: str,
    data_store_id: str,
    branch_id: str,
    document_id: str,
) -> None:
    """Retrieves a document from a Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located (for example, 'global', 'us', or 'eu').
        data_store_id: The ID of the data store (for example, 'example-data-store').
        branch_id: The ID of the branch (for example, 'default_branch' or '0').
        document_id: The ID of the document to retrieve (for example, 'example-document').
    """
    name = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}/branches/{branch_id}/documents/{document_id}"

    request = discoveryengine_v1.GetDocumentRequest(
        name=name,
    )

    try:
        response = client.get_document(request=request)
        print(f"Document name: {response.name}")
        print(f"Document ID: {response.id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get document '{document_id}' in data store '{data_store_id}' "
            f"(project={project_id}, location={location_id}, branch={branch_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1_documentservice_document_get]