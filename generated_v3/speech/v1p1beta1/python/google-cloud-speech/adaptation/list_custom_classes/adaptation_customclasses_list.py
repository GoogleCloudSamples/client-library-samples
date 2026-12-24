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

# [START speech_v1p1beta1_adaptation_customclasses_list]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1p1beta1

client = speech_v1p1beta1.AdaptationClient()


def list_custom_classes(project_id: str, location_id: str) -> None:
    """List custom classes for speech adaptation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for Speech-to-Text ('global', 'us', or 'eu').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        request = speech_v1p1beta1.ListCustomClassesRequest(parent=parent)
        response = client.list_custom_classes(request=request)

        for custom_class in response:
            print(f"Custom Class Name: {custom_class.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the parent resource exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListCustomClasses request failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END speech_v1p1beta1_adaptation_customclasses_list]