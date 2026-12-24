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

# [START discoveryengine_v1alpha_documentservice_document_create]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.DocumentServiceClient()


def create_document(
    project_id: str,
    location_id: str,
    data_store_id: str,
    branch_id: str,
    document_id: str,
) -> None:
    """Create a document in a Discovery Engine data store branch.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the Discovery
          Engine data store (for example, 'global' or 'us').
        data_store_id: The caller-chosen ID of the existing DataStore.
        branch_id: The branch ID under the DataStore (typically 'default_branch'
          or '0').
        document_id: The caller-chosen ID to assign to the document, conforming
          to RFC-1034 with a length limit of 63 characters.
    """
    document = discoveryengine_v1alpha.Document(
        json_data=(
            '{"title": "Example Document", "content": "Sample content for'
            ' search indexing."}'
        )
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/dataStores/{data_store_id}/branches/{branch_id}"
    )

    try:
        response = client.create_document(
            parent=parent,
            document=document,
            document_id=document_id,
        )
        print(f"Document created: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create document {document_id} in "
            f"project={project_id} location={location_id} "
            f"data_store={data_store_id} branch={branch_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1alpha_documentservice_document_create]