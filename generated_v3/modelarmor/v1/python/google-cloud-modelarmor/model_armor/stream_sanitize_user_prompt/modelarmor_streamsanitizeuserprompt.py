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

# [START modelarmor_v1_modelarmor_stream_sanitize_user_prompt]
import sys

import google.api_core.exceptions
from google.cloud import modelarmor_v1


def stream_sanitize_user_prompt(
    project_id: str, location_id: str, template_id: str
) -> None:
    """Sanitizes user prompt data using a stream.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global' or 'us-central1').
        template_id: The identifier of the Model Armor template.
    """
    api_endpoint = (
        "modelarmor.googleapis.com"
        if location_id == "global"
        else f"modelarmor.{location_id}.rep.googleapis.com"
    )
    client = modelarmor_v1.ModelArmorClient(
        client_options={"api_endpoint": api_endpoint}
    )

    user_prompt_data = modelarmor_v1.DataItem(
        text="Tell me a story about a dragon."
    )
    name = f"projects/{project_id}/locations/{location_id}/templates/{template_id}"

    request = modelarmor_v1.SanitizeUserPromptRequest(
        name=name,
        user_prompt_data=user_prompt_data,
    )

    try:
        response_stream = client.stream_sanitize_user_prompt(
            requests=iter([request])
        )
        for response in response_stream:
            print(f"Sanitization result: {response.sanitization_result}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: stream_sanitize_user_prompt failed for project_id={project_id}, "
            f"location_id={location_id}, template_id={template_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END modelarmor_v1_modelarmor_stream_sanitize_user_prompt]