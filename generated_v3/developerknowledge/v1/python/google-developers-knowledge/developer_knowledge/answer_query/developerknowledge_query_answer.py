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

# [START developerknowledge_v1_developerknowledge_answer_query]
import sys

import google.api_core.exceptions
from google import developer_knowledge_v1


def answer_query(query: str) -> None:
    """Answers queries using Google developer documentation.

    Args:
        query: The natural language query to answer using Google developer
            documentation, such as 'How to create a Cloud Storage bucket?'.
    """
    client = developer_knowledge_v1.DeveloperKnowledgeClient()

    request = developer_knowledge_v1.AnswerQueryRequest(
        query=query,
    )

    try:
        response = client.answer_query(request=request)
        print(f"Answer: {response.answer.answer_text}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: answer_query failed for query={query!r}: {exc}",
            file=sys.stderr,
        )
        raise
# [END developerknowledge_v1_developerknowledge_answer_query]