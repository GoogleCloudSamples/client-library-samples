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

# [START discoveryengine_v1alpha_documentservice_batch_get_documents_metadata]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha


def batch_get_documents_metadata(
    project_id: str, location_id: str, data_store_id: str, branch_id: str
) -> None:
    """Retrieves document metadata for documents matching specified criteria.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the data store (for example,
          'global').
        data_store_id: The ID of the DataStore.
        branch_id: The ID of the Branch, such as 'default_branch'.
    """
    client_options = (
        {"api_endpoint": f"{location_id}-discoveryengine.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1alpha.DocumentServiceClient(
        client_options=client_options
    )

    matcher = discoveryengine_v1alpha.BatchGetDocumentsMetadataRequest.Matcher(
        uris_matcher=discoveryengine_v1alpha.BatchGetDocumentsMetadataRequest.UrisMatcher(
            uris=["https://example.com/page1"]
        )
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/default_collection/dataStores/{data_store_id}/branches/{branch_id}"
    )

    request = discoveryengine_v1alpha.BatchGetDocumentsMetadataRequest(
        parent=parent,
        matcher=matcher,
    )

    try:
        response = client.batch_get_documents_metadata(request=request)
        if not response.documents_metadata:
            print("Documents Metadata Count: 0")
        for document_metadata in response.documents_metadata:
            print(f"Document URI: {document_metadata.matcher_value.uri}")
            print(f"State: {document_metadata.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: batch_get_documents_metadata failed for project={project_id} "
            f"location={location_id} data_store={data_store_id} branch={branch_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_documentservice_batch_get_documents_metadata]