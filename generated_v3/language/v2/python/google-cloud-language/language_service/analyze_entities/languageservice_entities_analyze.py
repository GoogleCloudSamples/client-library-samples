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

# [START language_v2_languageservice_analyze_entities]
import sys

import google.api_core.exceptions
from google.cloud import language_v2

client = language_v2.LanguageServiceClient()


def analyze_entities() -> None:
    """Analyze entities in a text document using the Language Service."""
    document = language_v2.Document(
        content="Google, headquartered in Mountain View, was founded by Larry Page and Sergey Brin.",
        type_=language_v2.Document.Type.PLAIN_TEXT,
        language_code="en",
    )

    try:
        response = client.analyze_entities(document=document)
        for entity in response.entities:
            print(f"Entity: {entity.name}")
            print(f"Type: {entity.type_.name}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Check the document formatting and content: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(f"Error: AnalyzeEntities request failed: {e}", file=sys.stderr)


# [END language_v2_languageservice_analyze_entities]