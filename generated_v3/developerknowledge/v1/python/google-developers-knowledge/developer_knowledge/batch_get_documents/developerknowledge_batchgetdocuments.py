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

# [START developerknowledge_v1_developerknowledge_batch_get_documents]
import sys

import google.api_core.exceptions
from google import developer_knowledge_v1


def batch_get_documents(document_id: str) -> None:
    """Retrieves a batch of documents using the Developer Knowledge API.

    Args:
        document_id: The document URI without scheme (for example,
            'docs.cloud.google.com/storage/docs/creating-buckets').
    """
    client = developer_knowledge_v1.DeveloperKnowledgeClient()

    names = [f"documents/{document_id}"]

    request = developer_knowledge_v1.BatchGetDocumentsRequest(names=names)

    try:
        response = client.batch_get_documents(request=request)
        for document in response.documents:
            print(f"Document name: {document.name}")
            if document.title:
                print(f"Document title: {document.title}")
            if document.uri:
                print(f"Document URI: {document.uri}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: Failed to batch get documents for document_id={document_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END developerknowledge_v1_developerknowledge_batch_get_documents]