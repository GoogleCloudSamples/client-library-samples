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

# [START speech_v2_speech_recognizer_delete]
import sys

from google.api_core.client_options import ClientOptions
from google.api_core.exceptions import GoogleAPICallError, NotFound
from google.cloud import speech_v2


def delete_recognizer(project_id: str, location_id: str, recognizer_id: str) -> None:
    """Deletes a Recognizer resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the Recognizer, such as 'global'.
        recognizer_id: The identifier of the Recognizer to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/recognizers/{recognizer_id}"

    client_options = None
    if location_id != "global":
        client_options = ClientOptions(
            api_endpoint=f"{location_id}-speech.googleapis.com"
        )

    client = speech_v2.SpeechClient(client_options=client_options)

    try:
        request = speech_v2.DeleteRecognizerRequest(name=name)
        operation = client.delete_recognizer(request=request)
        operation.result()
        print(f"Deleted recognizer: {name}")
    except NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except GoogleAPICallError as e:
        print(
            f"Error: DeleteRecognizer request failed for recognizer {recognizer_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END speech_v2_speech_recognizer_delete]