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

# [START ces_v1beta_evaluationservice_test_persona_voice]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.EvaluationServiceClient()


def test_persona_voice(
    project_id: str, location_id: str, app_id: str, persona_id: str
) -> None:
    """Test the voice of a persona in a CES app.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the CES app is located (for example, 'us').
        app_id: The ID of the CES App to test the persona voice for (for example, 'example-app-id').
        persona_id: The persona ID to test the voice for, or 'default'.
    """
    app = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
    text = "Hello, this is a test of the persona voice."

    request = ces_v1beta.TestPersonaVoiceRequest(
        app=app,
        persona_id=persona_id,
        text=text,
    )

    try:
        response = client.test_persona_voice(request=request)
        print(f"Synthesized audio content length: {len(response.audio)} bytes")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: test_persona_voice failed for project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}, persona_id={persona_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_test_persona_voice]