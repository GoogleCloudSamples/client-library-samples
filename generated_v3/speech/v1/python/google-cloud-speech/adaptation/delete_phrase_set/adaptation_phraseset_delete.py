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

# [START speech_v1_adaptation_phraseset_delete]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1

client = speech_v1.AdaptationClient()


def delete_phrase_set(project_id: str, location_id: str, phrase_set_id: str) -> None:
    """Delete a phrase set in Cloud Speech-to-Text.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The region or location where the phrase set resides. Cloud Speech-to-Text v1 supports 'global', 'us', and 'eu' (for example, 'global').
        phrase_set_id: The caller-assigned identifier of the existing phrase set to delete (for example, 'example-phrase-set-id'). Restrict to 4-63 characters using letters, numbers, and hyphens.
    """
    name = f"projects/{project_id}/locations/{location_id}/phraseSets/{phrase_set_id}"

    try:
        client.delete_phrase_set(name=name)
        print(f"Deleted phrase set: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete phrase set {phrase_set_id} in project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END speech_v1_adaptation_phraseset_delete]