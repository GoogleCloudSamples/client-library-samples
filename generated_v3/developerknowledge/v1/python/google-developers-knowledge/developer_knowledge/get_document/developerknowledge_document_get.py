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

# [START developerknowledge_v1_developerknowledge_document_get]
import sys

import google.api_core.exceptions
from google import developer_knowledge_v1


def get_document(document_id: str) -> None:
    """Retrieves a document resource from Developer Knowledge.

    Args:
        document_id: The identifier of the document, representing the
          documentation URI without scheme (for example,
          'docs.cloud.google.com/storage/docs/creating-buckets').
    """
    client = developer_knowledge_v1.DeveloperKnowledgeClient()

    name = f"documents/{document_id}"

    request = developer_knowledge_v1.GetDocumentRequest(
        name=name,
    )

    try:
        response = client.get_document(request=request)
        print(f"Document name: {response.name}")
        print(f"Document title: {response.title}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get document (document_id={document_id}, name={name}): {error}",
            file=sys.stderr,
        )
        raise
# [END developerknowledge_v1_developerknowledge_document_get]