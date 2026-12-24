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

# [START speech_v1_adaptation_customclass_delete]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1

client = speech_v1.AdaptationClient()


def delete_custom_class(
    project_id: str, location_id: str, custom_class_id: str
) -> None:
    """Use the delete_custom_class method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud location where the custom class resides.
          Supported values are 'global', 'us', or 'eu' (for example, 'global').
        custom_class_id: The ID of the custom class to delete (for example,
          'custom-class-1'). Must be 4-63 characters, starting with a letter,
          ending with an alphanumeric character, and containing only letters,
          numbers, and hyphens.
    """
    name = f"projects/{project_id}/locations/{location_id}/customClasses/{custom_class_id}"

    # Use a regional endpoint when a non-global location is specified.
    adaptation_client = (
        speech_v1.AdaptationClient(
            client_options={"api_endpoint": f"{location_id}-speech.googleapis.com"}
        )
        if location_id != "global"
        else client
    )

    try:
        adaptation_client.delete_custom_class(name=name)
        print(f"Deleted custom class: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete custom class {custom_class_id} in "
            f"project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END speech_v1_adaptation_customclass_delete]