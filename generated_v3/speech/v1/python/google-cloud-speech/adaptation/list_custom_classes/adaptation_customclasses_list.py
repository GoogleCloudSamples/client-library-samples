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

# [START speech_v1_adaptation_customclasses_list]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1

client = speech_v1.AdaptationClient()


def list_custom_classes(project_id: str, location_id: str) -> None:
    """List custom classes for speech adaptation in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the service is located (for
          example, 'global', 'us', or 'eu').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = speech_v1.ListCustomClassesRequest(parent=parent)

    try:
        page_result = client.list_custom_classes(request=request)
        for custom_class in page_result:
            print(f"Custom class name: {custom_class.name}")
            print(f"Custom class ID: {custom_class.custom_class_id}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the parent resource exists and the location is valid: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListCustomClasses request failed in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )


# [END speech_v1_adaptation_customclasses_list]