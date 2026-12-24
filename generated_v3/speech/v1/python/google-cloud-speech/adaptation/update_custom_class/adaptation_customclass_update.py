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

# [START speech_v1_adaptation_customclass_update]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1
from google.protobuf import field_mask_pb2

client = speech_v1.AdaptationClient()


def update_custom_class(
    project_id: str, location_id: str, custom_class_id: str
) -> None:
    """Updates an existing custom class with a new set of items.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the custom class (for example,
          'global', 'us', or 'eu').
        custom_class_id: The ID of the custom class to update.
    """
    custom_class = speech_v1.CustomClass(
        name=f"projects/{project_id}/locations/{location_id}/customClasses/{custom_class_id}",
        items=[
            speech_v1.CustomClass.ClassItem(value="red"),
            speech_v1.CustomClass.ClassItem(value="green"),
            speech_v1.CustomClass.ClassItem(value="blue"),
        ],
    )
    update_mask = field_mask_pb2.FieldMask(paths=["items"])

    adaptation_client = (
        speech_v1.AdaptationClient(
            client_options={
                "api_endpoint": f"{location_id}-speech.googleapis.com"
            }
        )
        if location_id != "global"
        else client
    )

    try:
        response = adaptation_client.update_custom_class(
            custom_class=custom_class,
            update_mask=update_mask,
        )
        print(f"Updated custom class: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the custom class exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateCustomClass request failed for custom class {custom_class_id} "
            f"at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END speech_v1_adaptation_customclass_update]