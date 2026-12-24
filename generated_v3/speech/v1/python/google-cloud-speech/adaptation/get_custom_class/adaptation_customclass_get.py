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

# [START speech_v1_adaptation_customclass_get]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1

client = speech_v1.AdaptationClient()


def get_custom_class(project_id: str, location_id: str, custom_class_id: str) -> None:
    """Retrieves an existing custom class from Cloud Speech-to-Text.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the custom class, such as 'global', 'us', or 'eu'.
        custom_class_id: The ID of the custom class to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/customClasses/{custom_class_id}"

    adaptation_client = client
    if location_id != "global":
        adaptation_client = speech_v1.AdaptationClient(
            client_options={"api_endpoint": f"{location_id}-speech.googleapis.com"}
        )

    try:
        request = speech_v1.GetCustomClassRequest(name=name)
        response = adaptation_client.get_custom_class(request=request)
        print(f"Retrieved custom class: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the custom class ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetCustomClass request failed for custom class {custom_class_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END speech_v1_adaptation_customclass_get]