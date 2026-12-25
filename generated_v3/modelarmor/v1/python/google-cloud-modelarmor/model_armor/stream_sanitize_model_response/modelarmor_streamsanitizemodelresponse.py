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

# [START modelarmor_v1_modelarmor_stream_sanitize_model_response]
import sys

from google.api_core import client_options
import google.api_core.exceptions
from google.cloud import modelarmor_v1


def stream_sanitize_model_response(
    project_id: str, location_id: str, template_id: str
) -> None:
    """Sanitizes model response stream data using a Model Armor template.

    Args:
        project_id: The Google Cloud project ID hosting the Model Armor template.
        location_id: The location where the Model Armor template is provisioned
          (for example, 'us-central1' or 'global').
        template_id: The resource ID of the Model Armor template.
    """
    api_endpoint = (
        "modelarmor.googleapis.com"
        if location_id == "global"
        else f"modelarmor.{location_id}.rep.googleapis.com"
    )
    client = modelarmor_v1.ModelArmorClient(
        client_options=client_options.ClientOptions(api_endpoint=api_endpoint)
    )

    name = f"projects/{project_id}/locations/{location_id}/templates/{template_id}"
    model_response_data = modelarmor_v1.DataItem(
        text="The generated model output text to be sanitized."
    )

    request = modelarmor_v1.SanitizeModelResponseRequest(
        name=name,
        model_response_data=model_response_data,
        streaming_mode=modelarmor_v1.StreamingMode.STREAMING_MODE_REALTIME,
    )

    try:
        response_stream = client.stream_sanitize_model_response(
            requests=iter([request])
        )
        for response in response_stream:
            print(f"Sanitization result: {response.sanitization_result}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: stream_sanitize_model_response failed for project_id={project_id}, "
            f"location_id={location_id}, template_id={template_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END modelarmor_v1_modelarmor_stream_sanitize_model_response]