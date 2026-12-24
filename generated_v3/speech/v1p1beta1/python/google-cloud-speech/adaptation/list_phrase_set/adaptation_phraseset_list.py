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

# [START speech_v1p1beta1_adaptation_phraseset_list]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1p1beta1

client = speech_v1p1beta1.AdaptationClient()


def list_phrase_set(project_id: str, location_id: str) -> None:
    """List phrase sets for speech adaptation.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location for the phrase sets (for example, 'global', 'us', or 'eu').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        request = speech_v1p1beta1.ListPhraseSetRequest(parent=parent)
        response = client.list_phrase_set(request=request)

        for phrase_set in response:
            print(f"Phrase set name: {phrase_set.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: list_phrase_set failed for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END speech_v1p1beta1_adaptation_phraseset_list]