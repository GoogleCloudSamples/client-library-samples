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

# [START speech_v1p1beta1_adaptation_customclass_delete]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1p1beta1

client = speech_v1p1beta1.AdaptationClient()


def delete_custom_class(project_id: str, location_id: str, custom_class_id: str) -> None:
    """Use the delete_custom_class method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the custom class, such as 'global', 'us', or 'eu'.
        custom_class_id: The identifier of the custom class to delete. This is a caller-specified identifier chosen when creating the custom class.
    """
    name = f"projects/{project_id}/locations/{location_id}/customClasses/{custom_class_id}"

    try:
        client.delete_custom_class(name=name)
        print(f"Deleted custom class: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the custom class exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteCustomClass request failed for custom class {custom_class_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END speech_v1p1beta1_adaptation_customclass_delete]