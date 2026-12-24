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

# [START speech_v1p1beta1_adaptation_phraseset_update]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1p1beta1
from google.protobuf import field_mask_pb2

client = speech_v1p1beta1.AdaptationClient()


def update_phrase_set(project_id: str, location_id: str, phrase_set_id: str) -> None:
    """Update an existing PhraseSet resource in Cloud Speech-to-Text Adaptation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the PhraseSet is located, such as 'global', 'us', or 'eu'.
        phrase_set_id: The ID of the PhraseSet to update.
    """
    phrase_set = speech_v1p1beta1.PhraseSet(
        name=f"projects/{project_id}/locations/{location_id}/phraseSets/{phrase_set_id}",
        boost=10.0,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["boost"])

    try:
        response = client.update_phrase_set(
            phrase_set=phrase_set,
            update_mask=update_mask,
        )
        print(f"Updated PhraseSet: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdatePhraseSet request failed for phrase set {phrase_set_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END speech_v1p1beta1_adaptation_phraseset_update]