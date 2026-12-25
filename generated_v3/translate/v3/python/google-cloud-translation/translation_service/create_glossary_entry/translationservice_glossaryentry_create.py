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

# [START translate_v3_translationservice_glossaryentry_create]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3

client = translate_v3.TranslationServiceClient()


def create_glossary_entry(project_id: str, location_id: str, glossary_id: str) -> None:
    """Creates a glossary entry in an existing glossary.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the glossary (for example,
            'us-central1').
        glossary_id: The ID of the existing parent glossary.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/glossaries/{glossary_id}"
    )

    source_term = translate_v3.GlossaryTerm(
        language_code="en",
        text="account",
    )
    target_term = translate_v3.GlossaryTerm(
        language_code="es",
        text="cuenta",
    )
    terms_pair = translate_v3.GlossaryEntry.GlossaryTermsPair(
        source_term=source_term,
        target_term=target_term,
    )
    glossary_entry = translate_v3.GlossaryEntry(
        terms_pair=terms_pair,
        description="A financial account term",
    )

    try:
        response = client.create_glossary_entry(
            parent=parent,
            glossary_entry=glossary_entry,
        )
        print(f"Created glossary entry: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create glossary entry in project_id={project_id} "
            f"location_id={location_id} glossary_id={glossary_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END translate_v3_translationservice_glossaryentry_create]