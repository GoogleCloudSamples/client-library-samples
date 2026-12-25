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

# [START modelarmor_v1beta_modelarmor_sanitize_user_prompt]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import modelarmor_v1beta


def sanitize_user_prompt(project_id: str, location_id: str, template_id: str) -> None:
    """Sanitize a user prompt using a Model Armor template.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID (for example, 'global' or 'us-central1').
        template_id: The ID of the Model Armor template.
    """
    api_endpoint = (
        "modelarmor.googleapis.com"
        if location_id == "global"
        else f"modelarmor.{location_id}.rep.googleapis.com"
    )
    client = modelarmor_v1beta.ModelArmorClient(
        client_options=ClientOptions(api_endpoint=api_endpoint)
    )
    name = f"projects/{project_id}/locations/{location_id}/templates/{template_id}"
    user_prompt_data = modelarmor_v1beta.DataItem(
        text="Draft a memo about security precautions."
    )
    request = modelarmor_v1beta.SanitizeUserPromptRequest(
        name=name,
        user_prompt_data=user_prompt_data,
    )

    try:
        response = client.sanitize_user_prompt(request=request)
        print(f"Sanitization result: {response.sanitization_result}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to sanitize user prompt for project={project_id} "
            f"location={location_id} template={template_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END modelarmor_v1beta_modelarmor_sanitize_user_prompt]