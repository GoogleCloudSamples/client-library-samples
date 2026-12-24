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

# [START speech_v2_speech_config_get]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import speech_v2


def get_config(project_id: str, location_id: str) -> None:
    """Retrieves the Speech-to-Text configuration for a project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or 'global' location for the Speech config.
    """
    api_endpoint = (
        f"{location_id}-speech.googleapis.com"
        if location_id != "global"
        else "speech.googleapis.com"
    )
    client = speech_v2.SpeechClient(
        client_options=ClientOptions(api_endpoint=api_endpoint)
    )

    name = f"projects/{project_id}/locations/{location_id}/config"

    request = speech_v2.GetConfigRequest(name=name)

    try:
        response = client.get_config(request=request)
        print(f"Config name: {response.name}")
        print(f"KMS key name: {response.kms_key_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the project and location identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetConfig request failed for config {name} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END speech_v2_speech_config_get]