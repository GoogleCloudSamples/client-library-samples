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

# [START discoveryengine_v1beta_documentservice_document_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta
from google.protobuf import field_mask_pb2

client = discoveryengine_v1beta.DocumentServiceClient()


def update_document(
    project_id: str,
    location_id: str,
    data_store_id: str,
    branch_id: str,
    document_id: str,
) -> None:
    """Updates a document in a Google Cloud Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID, such as 'global'.
        data_store_id: The ID of the data store.
        branch_id: The branch ID, typically 'default_branch' or '0'.
        document_id: The ID of the document to update.
    """
    document_name = (
        f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}/"
        f"branches/{branch_id}/documents/{document_id}"
    )

    document = discoveryengine_v1beta.Document(
        name=document_name,
        struct_data={
            "title": "Updated Title",
            "description": "Updated document description.",
        },
    )
    update_mask = field_mask_pb2.FieldMask(paths=["struct_data"])

    request = discoveryengine_v1beta.UpdateDocumentRequest(
        document=document,
        update_mask=update_mask,
    )

    try:
        response = client.update_document(request=request)
        print(f"Document updated: {response.name}")
        print(f"Document ID: {response.id}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update document {document_id} in data store "
            f"{data_store_id} (project={project_id}, location={location_id}, "
            f"branch={branch_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_documentservice_document_update]