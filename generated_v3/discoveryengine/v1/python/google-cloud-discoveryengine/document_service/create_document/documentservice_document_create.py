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

# [START discoveryengine_v1_documentservice_document_create]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.DocumentServiceClient()


def create_document(
    project_id: str,
    location_id: str,
    data_store_id: str,
    branch_id: str,
    document_id: str,
) -> None:
    """Creates a document in a specified branch.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the data store (for example, 'global').
        data_store_id: The ID of the target DataStore (for example, 'example-datastore-id'). This is a pre-existing resource.
        branch_id: The ID of the Branch under which to create the document (for example, 'default_branch' or '0'). This is a pre-existing resource.
        document_id: The caller-chosen ID to assign to the document. Must conform to RFC-1034 with a length limit of 128 characters (for example, lowercase alphanumeric characters and hyphens).
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"dataStores/{data_store_id}/branches/{branch_id}"
    )
    document = discoveryengine_v1.Document(
        json_data='{"title": "Example Document"}'
    )

    try:
        response = client.create_document(
            parent=parent,
            document=document,
            document_id=document_id,
        )
        print(f"Document created: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create document (project_id={project_id}, "
            f"location_id={location_id}, data_store_id={data_store_id}, "
            f"branch_id={branch_id}, document_id={document_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_documentservice_document_create]