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

# [START translate_v3_translationservice_glossary_create]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3

client = translate_v3.TranslationServiceClient()


def create_glossary(
    project_id: str, location_id: str, glossary_id: str, gcs_input_uri: str
) -> None:
    """Use the create_glossary method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        glossary_id: The caller-chosen unique identifier for the glossary to create.
        gcs_input_uri: The Cloud Storage URI of the input glossary file.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    glossary = translate_v3.Glossary(
        name=f"{parent}/glossaries/{glossary_id}",
        language_pair=translate_v3.Glossary.LanguageCodePair(
            source_language_code="en",
            target_language_code="ja",
        ),
        input_config=translate_v3.GlossaryInputConfig(
            gcs_source=translate_v3.GcsSource(input_uri=gcs_input_uri)
        ),
    )

    try:
        operation = client.create_glossary(parent=parent, glossary=glossary)
        result = operation.result()
        print(f"Created glossary: {result.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the glossary ID is unique or use a different identifier: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Check the resource path, language codes, and Cloud Storage URI syntax: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateGlossary request failed for glossary {glossary_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END translate_v3_translationservice_glossary_create]