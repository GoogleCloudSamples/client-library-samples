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

# [START speech_v1p1beta1_adaptation_phraseset_get]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1p1beta1

client = speech_v1p1beta1.AdaptationClient()


def get_phrase_set(project_id: str, location_id: str, phrase_set_id: str) -> None:
    """Retrieves an existing PhraseSet resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Speech-to-Text location of the PhraseSet. Supported values
          are 'global', 'us', or 'eu' (for example, 'global').
        phrase_set_id: The caller-chosen identifier of the PhraseSet to retrieve
          (for example, 'example-phrase-set-id'). Must be 4-63 characters starting
          with a letter and containing only letters, numbers, and hyphens.
    """
    name = f"projects/{project_id}/locations/{location_id}/phraseSets/{phrase_set_id}"

    try:
        response = client.get_phrase_set(name=name)
        print(f"Retrieved phrase set: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get phrase set {phrase_set_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END speech_v1p1beta1_adaptation_phraseset_get]