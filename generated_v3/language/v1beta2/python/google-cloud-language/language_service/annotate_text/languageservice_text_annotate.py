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

# [START language_v1beta2_languageservice_annotate_text]
import sys

import google.api_core.exceptions
from google.cloud import language_v1beta2

client = language_v1beta2.LanguageServiceClient()


def annotate_text() -> None:
    """Use the annotate_text method

    Args:

    """
    features = language_v1beta2.AnnotateTextRequest.Features(
        extract_syntax=True,
        extract_entities=True,
        extract_document_sentiment=True,
    )
    document = language_v1beta2.Document(
        content="Google, headquartered in Mountain View, was founded by Larry Page and Sergey Brin.",
        type_=language_v1beta2.Document.Type.PLAIN_TEXT,
    )
    encoding_type = language_v1beta2.EncodingType.UTF8

    try:
        response = client.annotate_text(
            document=document,
            features=features,
            encoding_type=encoding_type,
        )
        print(f"Detected language: {response.language}")
        print(f"Document sentiment score: {response.document_sentiment.score}")
        print(
            f"Document sentiment magnitude: {response.document_sentiment.magnitude}"
        )
        print(f"Number of sentences: {len(response.sentences)}")
        print(f"Number of tokens: {len(response.tokens)}")
        print(f"Number of entities: {len(response.entities)}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Verify the request document and parameters: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(f"Error: AnnotateText request failed: {e}", file=sys.stderr)


# [END language_v1beta2_languageservice_annotate_text]