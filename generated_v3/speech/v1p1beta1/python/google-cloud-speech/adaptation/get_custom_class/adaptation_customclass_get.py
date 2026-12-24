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

# [START speech_v1p1beta1_adaptation_customclass_get]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1p1beta1

client = speech_v1p1beta1.AdaptationClient()


def get_custom_class(project_id: str, location_id: str, custom_class_id: str) -> None:
    """Retrieve a custom class from the Speech-to-Text Adaptation API.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located (for example, 'global').
        custom_class_id: The ID of the custom class to retrieve (for example, 'custom-class-1').
    """
    name = f"projects/{project_id}/locations/{location_id}/customClasses/{custom_class_id}"

    try:
        response = client.get_custom_class(name=name)
        print(f"Retrieved custom class: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get custom class '{custom_class_id}' in project '{project_id}', location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END speech_v1p1beta1_adaptation_customclass_get]