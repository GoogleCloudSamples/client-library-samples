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

# [START speech_v1_adaptation_phraseset_create]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1

client = speech_v1.AdaptationClient()


def create_phrase_set(project_id: str, location_id: str, phrase_set_id: str) -> None:
    """Use the create_phrase_set method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the phrase set. Speech-to-Text v1 supports 'global', 'us', and 'eu'.
        phrase_set_id: The ID to use for the phrase set. Must be 4-63 characters, start with a letter, end with an alphanumeric character, and contain only lowercase letters, digits, and hyphens.
    """
    phrase_set = speech_v1.PhraseSet(
        phrases=[
            speech_v1.PhraseSet.Phrase(value="example phrase", boost=10.0),
        ],
        boost=15.0,
    )
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.create_phrase_set(
            parent=parent,
            phrase_set_id=phrase_set_id,
            phrase_set=phrase_set,
        )
        print(f"Created PhraseSet: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the phrase set ID is unique or delete the existing phrase set: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreatePhraseSet request failed for phrase set {phrase_set_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END speech_v1_adaptation_phraseset_create]