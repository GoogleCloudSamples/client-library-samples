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

# [START translate_v3_translationservice_glossaryentry_update]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3

client = translate_v3.TranslationServiceClient()


def update_glossary_entry(
    project_id: str, location_id: str, glossary_id: str, glossary_entry_id: str
) -> None:
    """Updates a glossary entry in a translation glossary.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the glossary is located, such as 'us-central1'.
        glossary_id: The identifier of the parent glossary.
        glossary_entry_id: The identifier of the glossary entry to update.
    """
    entry_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"glossaries/{glossary_id}/glossaryEntries/{glossary_entry_id}"
    )

    try:
        # Retrieve the entry to perform a full resource replacement
        glossary_entry = client.get_glossary_entry(name=entry_name)
        glossary_entry.description = "Updated glossary entry description"

        response = client.update_glossary_entry(glossary_entry=glossary_entry)
        print(f"Description: {response.description}")
        print(f"Resource Name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update glossary entry for project_id={project_id}, "
            f"location_id={location_id}, glossary_id={glossary_id}, "
            f"glossary_entry_id={glossary_entry_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END translate_v3_translationservice_glossaryentry_update]