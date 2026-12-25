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

# [START modelarmor_v1beta_modelarmor_stream_sanitize_model_response]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import modelarmor_v1beta


def stream_sanitize_model_response(
    project_id: str, location_id: str, template_id: str
) -> None:
    """Stream and sanitize a model response chunk using a Model Armor template.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the Model Armor template (for example, 'us-central1' or 'global').
        template_id: The ID of the Model Armor template used for sanitization.
    """
    endpoint = (
        "modelarmor.googleapis.com"
        if location_id == "global"
        else f"modelarmor.{location_id}.rep.googleapis.com"
    )
    client = modelarmor_v1beta.ModelArmorClient(
        client_options=ClientOptions(api_endpoint=endpoint)
    )

    model_response_data = modelarmor_v1beta.DataItem(
        text="Example model response chunk to inspect."
    )
    name = (
        f"projects/{project_id}/locations/{location_id}/templates/{template_id}"
    )
    request = modelarmor_v1beta.SanitizeModelResponseRequest(
        name=name,
        model_response_data=model_response_data,
    )

    try:
        responses = client.stream_sanitize_model_response(
            requests=iter([request])
        )
        for response in responses:
            print(
                f"Filter match state: {response.sanitization_result.filter_match_state.name}"
            )
            print(
                f"Invocation result: {response.sanitization_result.invocation_result.name}"
            )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: stream_sanitize_model_response failed for "
            f"project_id={project_id}, location_id={location_id}, "
            f"template_id={template_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END modelarmor_v1beta_modelarmor_stream_sanitize_model_response]