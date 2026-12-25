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

# [START translate_v3beta1_translationservice_detect_language]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3beta1

client = translate_v3beta1.TranslationServiceClient()


def detect_language(project_id: str, location_id: str) -> None:
    """Use the detect_language method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    content = "Hello, world!"

    request = translate_v3beta1.DetectLanguageRequest(
        parent=parent,
        content=content,
        mime_type="text/plain",
    )

    try:
        response = client.detect_language(request=request)
        for detected_language in response.languages:
            print(f"Language code: {detected_language.language_code}")
            print(f"Confidence: {detected_language.confidence}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Verify that the project ID, location, and input content are valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DetectLanguage request failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END translate_v3beta1_translationservice_detect_language]