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

# [START modelarmor_v1beta_modelarmor_sanitize_model_response]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import modelarmor_v1beta


def sanitize_model_response(
    project_id: str, location_id: str, template_id: str
) -> None:
    """Sanitizes model response content using a Model Armor template.

    Args:
        project_id: The Google Cloud project ID hosting the template.
        location_id: The region where the template is provisioned.
        template_id: The identifier of the template to use for sanitization.
    """
    client_options = ClientOptions(
        api_endpoint=f"modelarmor.{location_id}.rep.googleapis.com"
    )
    client = modelarmor_v1beta.ModelArmorClient(client_options=client_options)

    name = f"projects/{project_id}/locations/{location_id}/templates/{template_id}"
    model_response_data = modelarmor_v1beta.DataItem(
        text="The generated response to be inspected and sanitized."
    )
    request = modelarmor_v1beta.SanitizeModelResponseRequest(
        name=name,
        model_response_data=model_response_data,
    )

    try:
        response = client.sanitize_model_response(request=request)
        print(f"Sanitization result: {response.sanitization_result.filter_match_state}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to sanitize model response for project_id={project_id} "
            f"location_id={location_id} template_id={template_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END modelarmor_v1beta_modelarmor_sanitize_model_response]