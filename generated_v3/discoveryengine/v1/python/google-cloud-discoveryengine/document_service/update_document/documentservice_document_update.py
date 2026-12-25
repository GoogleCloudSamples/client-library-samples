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

# [START discoveryengine_v1_documentservice_document_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1
from google.protobuf import field_mask_pb2

client = discoveryengine_v1.DocumentServiceClient()


def update_document(
    project_id: str,
    location_id: str,
    data_store_id: str,
    branch_id: str,
    document_id: str,
) -> None:
    """Update a document in Google Cloud Discovery Engine.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location where the data store resides (for example, 'global', 'us', or 'eu').
        data_store_id: The ID of the data store containing the document.
        branch_id: The branch ID containing the document (for example, '0' or 'default_branch').
        document_id: The ID of the document to update.
    """
    document_name = (
        f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"
        f"/branches/{branch_id}/documents/{document_id}"
    )

    document = discoveryengine_v1.Document(
        name=document_name,
        struct_data={
            "title": "Updated Example Document Title",
            "category": "Documentation",
        },
    )
    update_mask = field_mask_pb2.FieldMask(paths=["struct_data"])

    try:
        request = discoveryengine_v1.UpdateDocumentRequest(
            document=document,
            update_mask=update_mask,
        )
        response = client.update_document(request=request)
        print(f"Document updated successfully: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update document {document_id} in branch {branch_id} "
            f"of data store {data_store_id} (project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_documentservice_document_update]