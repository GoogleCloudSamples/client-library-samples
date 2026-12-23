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

# [START speech_v1_adaptation_phraseset_update]
import sys
import google.api_core.exceptions
from google.cloud import speech_v1
from google.protobuf import field_mask_pb2

client = speech_v1.AdaptationClient()


def update_phrase_set(project_id: str, location_id: str, phrase_set_id: str) -> None:
    """Update the boost value of a Speech-to-Text phrase set.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location ID. Speech-to-Text supports 'global', 'us', and 'eu' (for example, 'global').
        phrase_set_id: The ID of the existing PhraseSet resource to update (for example, 'example-phrase-set-id').
    """
    adaptation_client = client
    if location_id != "global":
        adaptation_client = speech_v1.AdaptationClient(
            client_options={"api_endpoint": f"{location_id}-speech.googleapis.com"}
        )

    phrase_set_name = (
        f"projects/{project_id}/locations/{location_id}/phraseSets/{phrase_set_id}"
    )
    phrase_set = speech_v1.PhraseSet(
        name=phrase_set_name,
        boost=10.0,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["boost"])

    try:
        response = adaptation_client.update_phrase_set(
            phrase_set=phrase_set,
            update_mask=update_mask,
        )
        print(f"Updated phrase set: {response.name}")
        print(f"Updated boost value: {response.boost}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_phrase_set failed for project_id={project_id}, "
            f"location_id={location_id}, phrase_set_id={phrase_set_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END speech_v1_adaptation_phraseset_update]